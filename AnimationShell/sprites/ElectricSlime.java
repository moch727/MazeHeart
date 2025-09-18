import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class ElectricSlime extends EnemySprite {
	
	private static final long ROTATIONSPEED = 200;
	private static final double HEIGHT = 30;
	private static final double WIDTH = 30;
	
	private static final double ATTACK = 80;
	private static final double HEALTH = 250;
	
	private static ArrayList<Image> walkL = new ArrayList<Image>();
	private static ArrayList<Image> walkF = new ArrayList<Image>();
	
	private static ArrayList<Image> battleIdle = new ArrayList<Image>();

	
	public ElectricSlime(double centerX, double centerY,  ArrayList<Node> nodes, Universe universe) {
		super(centerX, centerY, HEIGHT, WIDTH, ROTATIONSPEED, nodes, universe);
		
		setAttack(ATTACK);
		setHealth(HEALTH);
		
		Action lightning = new Action(ActionType.ATTACK, getAttack(), 0, this, null, 0);
		actionList.add(lightning);
		
		walkF = generateImageList("res/Enemies/ElectricSlime/ElectricSlimeMove");
		
		battleIdle = generateImageList("res/Enemies/ElectricSlime/ElectricSlimeIdle");
		attackAnimation = generateImageList("res/Enemies/ElectricSlime/ElectricSlimeAttack");
		hitAnimation = generateImageList("res/Enemies/ElectricSlime/ElectricSlimeHit");
		deathAnimation = generateImageList("res/Enemies/ElectricSlime/ElectricSlimeDeath");
		
		setCurrentAnimationList(walkF);
		setTurnPriority(2);
	}

	public void update(Universe universe, long actual_delta_time) {
		
		if(universe instanceof BattleUniverse) {
			if(!actionProcess) {
				setCurrentAnimationList(battleIdle);
			}
		}
		else {
			moveEnemy(actual_delta_time); //pathfinding
		}
		animateSprite(actual_delta_time);
	}

}
