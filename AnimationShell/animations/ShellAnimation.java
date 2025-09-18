import java.util.ArrayList;

public class ShellAnimation implements Animation {

	private Universe first = new ForestUniverse();
	private Universe second = new CaveUniverse1();		//this would be another universe
	private Universe battle;
	private Universe Boss = new BossUniverse();
	private Universe current = first;
	private Universe caveBattle;
	private Universe bossBattle;
	
	private Universe previousUniverse;
	
	private ArrayList<DisplayableSprite> enemies = new ArrayList<DisplayableSprite>();
	private Background forestBattleBackground = new BattleBackground();
	private Background caveBattleBackground = new CaveBattleBackground();
	private Background bossBattleBackground = new BossBattleBackground();
	
	private boolean universeSwitched = false;
	private boolean animationComplete = false;
	
	private boolean isPlayerTurn = false;
	private Action selectedAction;
	
	public Universe getCurrentUniverse() {
		return current;
	}
	@Override
	public boolean getUniverseSwitched() {
		return universeSwitched;
	}
	
	public Action getSelectedAction() {
		return selectedAction;
	}
	
	public boolean getPlayerTurn() {
		return isPlayerTurn;
	}
	@Override
	public void acknowledgeUniverseSwitched() {
		this.universeSwitched = false;		
	}

	@Override
	public boolean isComplete() {
		return animationComplete;
	}
	
	public void addEnemiesToDisplay(DisplayableSprite enemy) {
		enemies.add(enemy);
	}

	@Override
	public void setComplete(boolean complete) {
		this.animationComplete = true;		
	}
	
	public void returnToPreviousUniverse() {
		enemies.clear();
		this.current = previousUniverse;
		this.universeSwitched = true;
	}
	
	@Override
	public void update(MapAnimationFrame frame, long actual_delta_time) {		
		if (KeyboardInput.getKeyboard().keyDownOnce(27)) {
			animationComplete = true;
		}
	}
	
	public Universe switchUniverse(String event) {
		if (event.equals("SwitchToBattle")) {
			previousUniverse = current;
			battle = new BattleUniverse(forestBattleBackground, enemies);
			this.current = battle;
			this.universeSwitched = true;
		}
		else if (event.equals("SwitchToCaveBattle")) {
			previousUniverse = current;
			caveBattle = new BattleUniverse(caveBattleBackground, enemies);
			this.current = caveBattle;
			this.universeSwitched = true;
		}
		else if (event.equals("SwitchToBossBattle")) {
			bossBattle = new BattleUniverse(bossBattleBackground, enemies);
			this.current = bossBattle;
			this.universeSwitched = true;
		}
		else {
			if (event.equals("SwitchToSecond")) {
				this.current = second;
				this.universeSwitched = true;
			}
			else if (event.equals("SwitchToFirst")) {
				this.current = first;
				this.universeSwitched = true;

			}
			else if (event.equals("SwitchToThird")) {
				this.current = second;
				this.universeSwitched = true;
			}
			else if (event.equals("SwitchToBoss")) {
				this.current = Boss;
				this.universeSwitched = true;
			}
		}

		return current;
	}
	
}
