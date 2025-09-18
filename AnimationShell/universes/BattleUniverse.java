import java.util.ArrayList;
import java.util.Comparator;

public class BattleUniverse implements Universe {

	private boolean complete = false;	
	private Player player1 = null;
	private Background background;
	private ArrayList<DisplayableSprite> sprites = new ArrayList<DisplayableSprite>();
	private ArrayList<Background> backgrounds = new ArrayList<Background>();
	private ArrayList<DisplayableSprite> disposalList = new ArrayList<DisplayableSprite>();
	
	private Action action = null;
	private boolean processAction = false;
	private boolean battleFinished = false;
	
	private CharacterSprite currentCharacter;
	private ArrayList<CharacterSprite> turnOrder = new ArrayList<CharacterSprite>();
	private int turnIndex = 0;
	
	private EffectSprite endEffect;
	private boolean deathEffectCompleted = false;
	private boolean next = false;
	private boolean gameOver = false;
	
	private static final Comparator<CharacterSprite> TURNORDER = new Comparator<CharacterSprite>() {
		public int compare(CharacterSprite character1, CharacterSprite character2) {
			return character1.getTurnPriority() - character2.getTurnPriority();
		}
		
	};
	
	public BattleUniverse(Background battleBackground, ArrayList<DisplayableSprite> enemies) {

		this.setXCenter(0);
		this.setYCenter(0);
		
		background = battleBackground;
		backgrounds.add(battleBackground);

		player1 = new Player(background.getCenterX() - 100, background.getCenterY());
		sprites.add(player1);
		
		for(DisplayableSprite enemy : enemies) {
			((EnemySprite) enemy).setCenterX(background.getCenterX() + 100);
			if(enemy instanceof Boss) {
				((EnemySprite) enemy).setCenterY(player1.getCenterY() - 40);
			}
			else {
				((EnemySprite) enemy).setCenterY(player1.getCenterY());
			}

			sprites.add(enemy);
		}
		
		sprites.add(new BagItemSprite(-1000, -1000));
		
		for(DisplayableSprite sprite : sprites){
			if(sprite instanceof CharacterSprite) {
				turnOrder.add((CharacterSprite) sprite);
			}
		}
		turnOrder.sort(TURNORDER);
		
		currentCharacter = turnOrder.get(0);
	}

	public double getScale() {
		return 2.4; //3.4
	}

	public double getXCenter() {
		return background.getCenterX();
	}

	public double getYCenter() {
		return background.getCenterY();
	}

	public void setXCenter(double xCenter) {
	}

	public void setYCenter(double yCenter) {
	}

	public boolean isComplete() {
		return complete;
	}

	public void setComplete(boolean complete) {
		complete = true;
	}

	public ArrayList<Background> getBackgrounds() {
		return backgrounds;
	}	

	public ArrayList<DisplayableSprite> getSprites() {
		return sprites;
	}
	
	public DisplayableSprite getPlayer() {
		return player1;
	}
	
	public Action getAction() {
		return action;
	}
	
	public CharacterSprite getCurrentCharacter() {
		return currentCharacter;
	}

	public boolean centerOnPlayer() {
		return false;
	}		

	public void update(BattleAnimationFrame battleFrame, long actual_delta_time) {
		if(!battleFinished) {
			currentCharacter = turnOrder.get(turnIndex);
			
			if(action == null) {
				if(currentCharacter instanceof Player) {
					action = battleFrame.selectAction();
				}
				else {
					action = ((EnemySprite) currentCharacter).chooseAction();
					//Enemy make decision for action
				}
			}
			
			setupAction(battleFrame);

			
			battleFrame.update(actual_delta_time);
			for (int i = 0; i < sprites.size(); i++) { //Update sprites
				DisplayableSprite sprite = sprites.get(i);
				sprite.update(this, actual_delta_time);
	    	}
			
			disposeSprites();
			
			if(processAction) {
				boolean processingDone;
				
				if(action.getActionType() == ActionType.ATTACK || action.getActionType() == ActionType.DEBUFF) {
					processingDone = checkActionProcess(); //has all effects and animations played?
				}
				else {
					processingDone = true;
				}
				
				if(processingDone) {
					if(player1.getHealth() <= 0 || turnOrder.get(1).getHealth() <= 0) { //Check if battle should end : player dies or enemy dies
						String promptText = null;
						if(player1.getHealth() <= 0) {
							player1.setDispose(true);
							promptText = "You were defeated";
							gameOver = true;
						}
						else {
							action.getTarget().setDispose(true);
							
							if(action.getTarget() instanceof Boss) {
								promptText = "Congratulations! You beat the boss!";
							}
							else {
								promptText = "You defeated " + action.getTarget().getClass().getName() + "!";
								
								if(action.getTarget() instanceof Bat || action.getTarget() instanceof Spider) {
									player1.increaseBaseHealth(20);
									promptText += " You gained 20 HP!";
								}
								else {
									player1.increaseBaseAttack(10);
									promptText += " You gained 10 attack!";
								}
							}

						}
						battleFrame.setPromptText(promptText);
						
				    	endEffect = new EffectSprite(action.getTarget().centerX, action.getTarget().centerY, action);
				    	sprites.add(endEffect);
				    	
						battleFinished = true;
					}
					else {
						if(battleFrame.getNext()) {
							if(action.getActionType() == ActionType.RUN && action.getEffectPercent() == 6) { //if dice returns 6
								deathEffectCompleted = true;
								battleFinished = true;
							}
							else {
								switchToNextTurn(battleFrame);
							}
						}
						
					}
				}
			}
		}
		else {
			battleFrame.promptClicked();
			next = battleFrame.getNext();
			
			if(action.getActionType() == ActionType.ATTACK) {
				endEffect.update(this, actual_delta_time);
				deathEffectCompleted = endEffect.getDispose();
			}
			
			if(deathEffectCompleted && next) {
				battleFrame.removeAll();
				battleFrame.getParent().remove(battleFrame);
			}
			disposeSprites();
		}

	}
	
	private void setupAction(BattleAnimationFrame battleFrame) {
		if(action != null && !processAction) {
			action.setOwner(currentCharacter);

			if(action.getActionType() == ActionType.ATTACK || action.getActionType() == ActionType.DEBUFF) {
				if(action.getOwner() instanceof Player) {
					action.setDamage(action.getDamage() * action.getOwner().getAttack());
				}
				
				
				if(turnIndex + 1 != turnOrder.size()) {
					action.setTarget(turnOrder.get(turnIndex + 1));
				}
				else {
					action.setTarget(turnOrder.get(0));
				}
				
	        	action.setDamage(action.getDamage() * action.getTarget().getDefense());
	        	
	        	battleFrame.setPromptText(action.getOwner().getClass().getName() + " did " + Integer.toString((int)action.getDamage()) + " damage to " + action.getTarget().getClass().getName() + "!");
				
		    	EffectSprite effect = new EffectSprite(action.getTarget().centerX, action.getTarget().centerY, action);
		    	sprites.add(effect);
		    	
				action.getTarget().manageAction(action);
			}
	        else if(action.getActionType() == ActionType.DEFEND) {
	        	battleFrame.setPromptText("You defended");
	        }
	        else if(action.getActionType() == ActionType.RUN) {
//	        	battleFrame.setPromptText("You defended");
	        }
			
			//Manage animation for everything affected
			battleFrame.manageAction(); 
			action.getOwner().manageAction(action);
			
			processAction = true;
		}
	}
	
	private void switchToNextTurn(BattleAnimationFrame battleFrame) {
		if(battleFrame.getNext()) {
			if(turnIndex + 1 != turnOrder.size()) {
				turnIndex++;
			}
			else {
				turnOrder.sort(TURNORDER);
				turnIndex = 0;
			}
			
			Boss boss = null;
			for(CharacterSprite character : turnOrder) {
				character.setActionProcess(false);
				if(character instanceof Boss) {
					boss = (Boss) character;
				}
			}
			
			if(background instanceof BossBattleBackground && boss != null && boss.getTurnCount() <= 0) {
				action = new Action(ActionType.ATTACK, 1000, 0, boss, player1, 0);
				processAction = false;
			}
			else {
				//reset all action process for player, enemy
				
				battleFrame.setPromptText(turnOrder.get(turnIndex).getClass().getName() + "'s turn!");
				
				processAction = false;
				action = null;
			}

		}
	}
	
	private boolean checkActionProcess() {
		boolean processingDone = true;
		for(CharacterSprite character : turnOrder) {  // other sprites have finished their processing too?
			if(character.getActionProcess()) {
				processingDone = false;
				break;
			}
		}
		
		if(processingDone) {
			for(DisplayableSprite sprite : sprites) { //has effect finished?
				if(sprite instanceof EffectSprite && !((EffectSprite) sprite).getAnimationOver()) {
					processingDone = false;
					break;
				}
			}
		}
		
		return processingDone;
	}
	
    protected void disposeSprites() {
        
    	//collect a list of sprites to dispose
    	//this is done in a temporary list to avoid a concurrent modification exception
		for (int i = 0; i < sprites.size(); i++) {
			DisplayableSprite sprite = sprites.get(i);
    		if (sprite.getDispose() == true) {
    			disposalList.add(sprite);
    		}
    	}
		
		//go through the list of sprites to dispose
		//note that the sprites are being removed from the original list
		for (int i = 0; i < disposalList.size(); i++) {
			DisplayableSprite sprite = disposalList.get(i);
			sprites.remove(sprite);
    	}
		
		//clear disposal list if necessary
    	if (disposalList.size() > 0) {
    		disposalList.clear();
    	}
    }

	public void update(Animation animation, long actual_delta_time) {
		if(battleFinished && deathEffectCompleted && next) {
			if(gameOver) {
				animation.setComplete(true);
			}
			else {
				if(background instanceof BossBattleBackground) {
					animation.setComplete(true);
				}
				else {
					((ShellAnimation) animation).returnToPreviousUniverse();
				}
			}
		}
	}

	@Override
	public Node getGoalNode() {
		// TODO Auto-generated method stub
		return null;
	}
}
