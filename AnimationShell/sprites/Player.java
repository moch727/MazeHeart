import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class Player extends CharacterSprite {
	
	private static final long ROTATIONSPEED = 60;
	private static double baseHealth = 300;
	private static double baseAttack = 50;

	private final double VELOCITY = 200;
	
	private static ArrayList<Image> walkF = new ArrayList<Image>();
	private static ArrayList<Image> walkB = new ArrayList<Image>();
	private static ArrayList<Image> walkL = new ArrayList<Image>();
	private static ArrayList<Image> walkR = new ArrayList<Image>();
	
	private static ArrayList<Image> battleIdle = new ArrayList<Image>();

	protected static Player thePlayer;
	
	public Player(double centerX, double centerY, double height, double width, Universe universe) {
		super(centerX, centerY, height, width, ROTATIONSPEED, universe);
	}

	public Player(double centerX, double centerY) {
		super(centerX, centerY, ROTATIONSPEED);
		
		thePlayer = this;
		
		setHealth(baseHealth);
		setAttack(baseAttack);
		
		walkF = generateImageList("res/Player/PlayerWalkF");
		walkB = generateImageList("res/Player/PlayerWalkB");
		walkL = generateImageList("res/Player/PlayerWalkL");
		walkR = generateImageList("res/Player/PlayerWalkR");
		
		battleIdle = generateImageList("res/Player/PlayerBattleIdle");
		attackAnimation = generateImageList("res/Player/PlayerAttack");
		hitAnimation = generateImageList("res/Player/PlayerHit");
		deathAnimation = generateImageList("res/Player/PlayerDeath");

		setTurnPriority(1);
		setCurrentAnimationList(walkB);
	}
	
	public double getBaseHealth() {
		return baseHealth;
	}
	
	public void increaseBaseHealth(double increase) {
		baseHealth += increase;
	}
	
	public void increaseBaseAttack(double increase) {
		baseAttack += increase;
	}
	
 	public void update(Universe universe, long actual_delta_time) {
 		
		if(universe instanceof BattleUniverse) {
			if(!actionProcess && this.getHealth() > 0) {
				enableAnimation(true);
				setCurrentAnimationList(battleIdle);
//				imageIndex = 0;
			}
		}
		else {
			controlMovement(universe, actual_delta_time);
		}
		
		animateSprite(actual_delta_time);
	}
	
	private void controlMovement(Universe universe, long actual_delta_time) {
		double velocityX = 0;
		double velocityY = 0;
		
		KeyboardInput keyboard = KeyboardInput.getKeyboard();
		
		//LEFT	
		if (keyboard.keyDown(37) && velocityY == 0) {
			velocityX -= VELOCITY;
		}
		// RIGHT
		else if (keyboard.keyDown(39) && velocityY == 0) {
			velocityX += VELOCITY;
		}
		else {
			velocityX = 0;
		}
		
		//UP
		if (keyboard.keyDown(38) && velocityX == 0) {
			velocityY -= VELOCITY;			
		}
		// DOWN
		else if (keyboard.keyDown(40) && velocityX == 0) {
			velocityY += VELOCITY;			
		}
		else {
			velocityY = 0;
		}
		
		double deltaX = actual_delta_time * 0.001 * velocityX;
		if(!checkCollisionWalls(universe, deltaX, 0)) {
			setCenterX(getCenterX() + deltaX);
//			this.centerX += deltaX;
		}
		else {
			deltaX = 0;
		}
        
		double deltaY = actual_delta_time * 0.001 * velocityY;
		if(!checkCollisionWalls(universe, 0, deltaY)) {
			setCenterY(getCenterY() + deltaY);
		}
		else {
			deltaY = 0;
		}
		
		if(deltaX != 0 || deltaY != 0) {
			enableAnimation(true);
		}
		
    	if(deltaX != 0 ) {
    		if(deltaX > 0) {
    			setCurrentAnimationList(walkR);
    		}
    		else {
    			setCurrentAnimationList(walkL);
    		}
    		
    	}
    	else if(deltaY != 0 ) {
    		if(deltaY > 0) {
    			setCurrentAnimationList(walkF);
    		}
    		else {
    			setCurrentAnimationList(walkB);
    		}
    	}
    	else {
    		enableAnimation(false);
    	}
	}
	
	private boolean checkCollisionWalls(Universe universe, double deltaX, double deltaY) {
		boolean hasCollided = false;
		for (DisplayableSprite sprite : universe.getSprites()) {
//			if (sprite instanceof BarrierSprite && CollisionDetection.pixelBasedOverlaps(this,sprite,deltaX, deltaY)) {		
			if (sprite instanceof BarrierSprite && CollisionDetection.overlaps(
					this.getMinX() + deltaX, 
					this.getMinY() + deltaY, 
					this.getMaxX() + deltaX, 
					this.getMaxY() + deltaY, 
					sprite.getMinX(), 
					sprite.getMinY(), 
					sprite.getMaxX(), 
					sprite.getMaxY())) {
				hasCollided = true;
			}
		}
		return hasCollided;
	}

}