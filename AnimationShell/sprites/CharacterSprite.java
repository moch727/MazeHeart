import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class CharacterSprite implements DisplayableSprite {
	
	private final int TURNPRIORITY = 0; //initial turn priority that the character would have
	
	protected Universe universe = null;
	private double health = 0;
	private double defense = 1;
	private double attack = 0;
	
	private boolean defenseActive = false;
	
	private final long ROTATIONSPEED;
	private long rotationSpeed;
	private static Image image;
	protected int imageIndex = 0;
	
	protected double centerX = 0;
	protected double centerY = 0;
	private double width = 35;
	private double height = 35;
	boolean dispose = false;
	private boolean animate = true;
	protected boolean actionProcess = false;

	private int turnPriority;

	private final double VELOCITY = 200;

	protected ArrayList<Image> currentAnimationList;
	
	protected ArrayList<Image> hitAnimation;
	protected ArrayList<Image> deathAnimation;
	protected ArrayList<Image> attackAnimation;
	
	private ArrayList<Action> actionList;
	
	private Action activeEffect;
	protected int effectDuration = 0;

	private double currentScale = 1;

	public CharacterSprite(double centerX, double centerY, double height, double width, long rotationSpeed, Universe universe) {
		this(centerX, centerY, rotationSpeed);
		this.height = height;
		this.width = width;
		this.universe = universe;
	}

	public CharacterSprite(double centerX, double centerY, long rotationSpeed) {

		this.centerX = centerX;
		this.centerY = centerY;
		this.ROTATIONSPEED = rotationSpeed;
	}
	
	public ArrayList<Image> generateImageList(String directory) {
        File folder = new File(directory);
        File[] files = folder.listFiles();
        ArrayList<Image> imageList = new ArrayList<Image>();
        for (File file: files) {
            try {
                imageList.add(ImageIO.read(file));
            } 
            catch (IOException e) {
                e.printStackTrace();
            }
        }
        return imageList;      
    }

	public Image getImage() { 
		if(currentAnimationList != null) {
			image = setImage();
		}
		return image;
	}
	
	public ArrayList<Action> getActionList(){
		return actionList;
	}
	
	public void addAction(Action action) {
		actionList.add(action);
	}
	
	public void setAttack(double attack) {
		this.attack = attack;
	}
	
	public double getAttack() {
		return attack;
	}
	
	public void setHealth(double health) {
		this.health = health;
	}
	
	public double getHealth() {
		return health;
	}
	
	public void setDefense(double defense) {
		this.defense = defense;
	}
	
	public double getDefense() {
		return defense;
	}
	
	public int getEffectDuration() {
		return effectDuration;
	}
	
	//DISPLAYABLE
	
	public boolean getVisible() {
		return true;
	}
	
	public boolean getActionProcess() {
		return actionProcess;
	}
	
	public void setActionProcess(boolean actionProcess) {
		this.actionProcess = actionProcess;
	}
	
	public int getTurnPriority() {
		return turnPriority;
	}
	
	public void setTurnPriority(int turnPriority) {
		this.turnPriority = turnPriority;
	}
	
	public double getMinX() {
		return centerX - (width * currentScale / 2);
	}

	public double getMaxX() {
		return centerX + (width * currentScale / 2);
	}

	public double getMinY() {
		return centerY - (height * currentScale / 2);
	}

	public double getMaxY() {
		return centerY + (height * currentScale / 2);
	}

	public double getHeight() {
		return height * currentScale;
	}

	public double getWidth() {
		return width * currentScale;
	}

	public double getCenterX() {
		return centerX;
	}

	public double getCenterY() {
		return centerY;
	}
	
	public void setCenterX(double centerX) {
		this.centerX = centerX;
	}

	public void setCenterY(double centerY) {
		this.centerY = centerY;
	}
	
	public boolean getDispose() {
		return dispose;
	}
	
	public void setCurrentAnimationList(ArrayList<Image> currentAnimationList) {
		this.currentAnimationList = currentAnimationList;
	}
	
	public void enableAnimation(boolean animate) {
		this.animate = animate;
	}
	public void update(Universe universe, long actual_delta_time) {
		
		if (this.universe == null) {
			this.universe = universe;
		}
	}
	
	public void animateSprite(long actual_delta_time) {
		if(animate) {
			rotationSpeed -= actual_delta_time;
	        if (rotationSpeed < 0) {
	            if (imageIndex < currentAnimationList.size() - 1) {
	                imageIndex++;
	                rotationSpeed = (long) (ROTATIONSPEED * 0.6);
	            }
	            else {
	            	imageIndex = 0;
	                rotationSpeed = ROTATIONSPEED;
	                if(actionProcess) {
	                	actionProcess = false;
	                }
	            }          
	        }
		}
		else {
			imageIndex = 0;
            rotationSpeed = ROTATIONSPEED;
		}
    }
	
	public void manageAction(Action action) {
		actionProcess = true;
		if(turnPriority != TURNPRIORITY) {
			turnPriority = TURNPRIORITY;
		}
		
		if(activeEffect == null) {
			if(action.getActionType() == ActionType.DEBUFF) {
				effectDuration = 3;
				activeEffect = action;
			}
		}
		else {
			if(effectDuration > 0) {
				health -= health * activeEffect.getEffectPercent();
				effectDuration--;
			}
			else {
				activeEffect = null;
				effectDuration = 0;
			}
			
		}
		
		if(action.getActionType() == ActionType.ATTACK || action.getActionType() == ActionType.DEBUFF) {
			imageIndex = 0;
			if(action.getOwner() == this) {
				currentAnimationList = attackAnimation;
			}
			else {
				setHealth(health - action.getDamage());
				
				if(defenseActive) {
					defense = 1;
					defenseActive = false;
				}
				
				turnPriority += action.getTurnPenalty();
				
				if(health <= 0) {
					health = 0;
					currentAnimationList = deathAnimation;
				}
				else {
					currentAnimationList = hitAnimation;
				}
			}
		}
		else if(action.getActionType() == ActionType.DEFEND) {
			defense = action.getEffectPercent();
			defenseActive = true;
		}
		else if(action.getActionType() == ActionType.DEBUFF) {
			
		}
		

	}
	
	private Image setImage() {
		return currentAnimationList.get(imageIndex);
	}
	
	public void setDispose(boolean dispose) {
		this.dispose = dispose;
	}
	
}