import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class Bat extends EnemySprite {
	
	private static final long ROTATIONSPEED = 100;
	private static final double HEIGHT = 30;
	private static final double WIDTH = 30;
	
	private ArrayList<Image> walkL = new ArrayList<Image>();
	private ArrayList<Image> walkR = new ArrayList<Image>();
	
	private ArrayList<Image> battleIdle = new ArrayList<Image>();
	
	public Bat(double centerX, double centerY,  ArrayList<Node> nodes, Universe universe) {
		super(centerX, centerY, HEIGHT, WIDTH, ROTATIONSPEED, nodes, universe);
		
		setAttack(50);
		setHealth(200);
		
		Action biteBat = new Action(ActionType.ATTACK, getAttack(), 0, this, null, 0);
		actionList.add(biteBat);
		
		
		walkR = generateImageList("res/Enemies/Bat/BatRight");
		walkL = generateImageList("res/Enemies/Bat/BatLeft");
		
		battleIdle = generateImageList("res/Enemies/Bat/BatLeft");
		
		attackAnimation = generateImageList("res/Enemies/Bat/BatAttack");
		hitAnimation = generateImageList("res/Enemies/Bat/BatHit");
		deathAnimation = generateImageList("res/Enemies/Bat/BatDeath");
		
		setCurrentAnimationList(walkR);
		setTurnPriority(2);
	}

	public void update(Universe universe, long actual_delta_time) {
		
		if(universe instanceof BattleUniverse) {
			if(!actionProcess) {
				setCurrentAnimationList(battleIdle);
			}
		}
		else {
			//Add Pathfinding
		}

		animateSprite(actual_delta_time);

    	
	}

}
