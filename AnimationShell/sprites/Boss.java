import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class Boss extends EnemySprite {
	
	private final double HEALTH = 700;
	private final double ATTACK = 50;
	private static final long ROTATIONSPEED = 300;
	private static final double HEIGHT = 150;
	private static final double WIDTH = 150;
	
//	private ArrayList<Image> walkF = new ArrayList<Image>();
//	private ArrayList<Image> walkB = new ArrayList<Image>();
//	
//	private ArrayList<Image> walkL = new ArrayList<Image>();
	private ArrayList<Image> idle = new ArrayList<Image>();
	
	private int turnCount = 11;

	
	public Boss(double centerX, double centerY,  ArrayList<Node> nodes, Universe universe) {
		super(centerX, centerY, HEIGHT, WIDTH, ROTATIONSPEED, nodes, universe);
		
		setHealth(HEALTH);
		setAttack(ATTACK);
		
		Action explosion = new Action(ActionType.ATTACK, getAttack(), 0, this, null, 0);
		actionList.add(explosion);
		
		idle = generateImageList("res/Enemies/Boss/BossIdle");
		
		attackAnimation = generateImageList("res/Enemies/Boss/BossAttack");
		hitAnimation = generateImageList("res/Enemies/Boss/BossHit");
		deathAnimation = generateImageList("res/Enemies/Boss/BossDeath");
		
		
		setCurrentAnimationList(idle);
		setTurnPriority(2);
	}
	
	public int getTurnCount() {
		return turnCount;
	}
	
	public void setActionProcess(boolean actionProcess) {
		this.actionProcess = actionProcess;
		turnCount--;
	}

	public void update(Universe universe, long actual_delta_time) {
		
		if(universe instanceof BattleUniverse) {
			if(!actionProcess) {
				setCurrentAnimationList(idle);
			}

		}
		else {
			//Add Pathfinding
		}

		animateSprite(actual_delta_time);

    	
	}

}
