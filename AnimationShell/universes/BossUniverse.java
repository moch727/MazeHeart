import java.util.ArrayList;

public class BossUniverse implements Universe {

	private boolean complete = false;	
	private DisplayableSprite player1 = null;
	public ArrayList<DisplayableSprite> boss = null;
	private ArrayList<DisplayableSprite> sprites = new ArrayList<DisplayableSprite>();
	private ArrayList<Background> backgrounds = new ArrayList<Background>();
	private ArrayList<DisplayableSprite> disposalList = new ArrayList<DisplayableSprite>();
	private ArrayList<Node> graphs;
	
	public BossUniverse () {

		this.setXCenter(0);
		this.setYCenter(0);
		player1 = new Player(-100,100);
		BossBackground background = new BossBackground();
		backgrounds.add(background);
		boss = background.getBoss(null, null);
		sprites.addAll(background.getBarriers());
		sprites.addAll(background.getSpawn());
		
		sprites.addAll(boss);
		sprites.add(new BagItemSprite(-1000, -1000));
		player1 = new Player(background.getSpawn().get(0).getCenterX(), background.getSpawn().get(0).getCenterY());
		sprites.add(player1);
	}

	public double getScale() {
		return 5;
	}

	public double getXCenter() {
		return player1.getCenterX(); //change when player enters combat
	}

	public double getYCenter() {
		return player1.getCenterY();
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

	public void update(Animation animation, long actual_delta_time) {

		for (int i = 0; i < sprites.size(); i++) {
			DisplayableSprite sprite = sprites.get(i);
			sprite.update(this, actual_delta_time);
    	} 
		for (DisplayableSprite boss : boss) {
        	if (CollisionDetection.pixelBasedOverlaps(player1, boss)) {
        		((ShellAnimation) animation).addEnemiesToDisplay(boss);
        		animation.switchUniverse("SwitchToBossBattle");
        	}
    	}
    
		
		disposeSprites();
		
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

	@Override
	public Node getGoalNode() {
		// TODO Auto-generated method stub
		return null;
	}
}
