import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class Spider extends EnemySprite {

	private static final long ROTATIONSPEED = 200;
	private static final double HEIGHT = 18;
	private static final double WIDTH = 30;
	
	private static final double ATTACK = 30;
	private static final double HEALTH = 100;
	
	private final double VELOCITY = 200;

	private static ArrayList<Image> walkF = new ArrayList<Image>();
	private static ArrayList<Image> walkL = new ArrayList<Image>();

	private static ArrayList<Image> battleIdle = new ArrayList<Image>();

	public Spider(double centerX, double centerY,  ArrayList<Node> nodes, Universe universe) {
		super(centerX, centerY, HEIGHT, WIDTH, ROTATIONSPEED, nodes, universe);

		setAttack(ATTACK);
		setHealth(HEALTH);

		Action bite = new Action(ActionType.ATTACK, getAttack(), 0, this, null, 0);
		actionList.add(bite);

		Action poison = new Action(ActionType.DEBUFF, 20, 0.1, this, null, -1); //-0.1% of target hp per tick
		actionList.add(poison);


		walkF = generateImageList("res/Enemies/Spider/SpiderFront/SpiderFrontMove");
		walkL = generateImageList("res/Enemies/Spider/SpiderEnemyLeft/SpiderLeftMove");

		battleIdle = generateImageList("res/Enemies/Spider/SpiderEnemyLeft/SpiderLeftIdle");

		attackAnimation = generateImageList("res/Enemies/Spider/SpiderEnemyAttack");
		hitAnimation = generateImageList("res/Enemies/Spider/SpiderEnemyHit");
		deathAnimation = generateImageList("res/Enemies/Spider/SpiderEnemyDeath");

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
