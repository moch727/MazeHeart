
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
 
public class EffectSprite implements DisplayableSprite {
	private final long ROTATIONSPEED = 60;
	private long rotationSpeed;
	
	private static Image image;
	private int imageIndex = 0;
	
	private boolean visible = true;
	private double centerX = 0;
	private double centerY = 0;
	private double width = 42;
	private double height = 50;
	private boolean dispose = false;
	
	private Action action;
	private boolean isPassiveEffect = false;
	
	private ArrayList<Image> effectList;
	private ArrayList<Image> passiveEffectList;
	
	private boolean animationOver = false;
		
	public EffectSprite(double centerX, double centerY, Action action) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.action = action;
        
        CharacterSprite character = action.getOwner();
        
        if(action.getTarget().getHealth() <= 0) {
        	effectList = generateImageList("res/Effects/DeathEffect");
        }
        else {
    		if(character instanceof Player) {
    			effectList = generateImageList("res/Effects/SlashEffect");
    		}
    		else if (character instanceof Spider) {
    			if(action.getActionType() == ActionType.DEBUFF) { //for poison attack
        			effectList = generateImageList("res/Effects/PoisonEffect");
        			if(action.getTarget().getEffectDuration() <= 0) {
            			passiveEffectList = generateImageList("res/Effects/PoisonedEffect");
            			isPassiveEffect = true;
        			} 
    			}
    			else { //for bite attack
    				effectList = generateImageList("res/Effects/BiteEffect");
    			}

    		}
    		else if(character instanceof Bat) {
    			effectList = generateImageList("res/Effects/BiteEffect");
    		}
    		else if (character instanceof ElectricSlime) {
    			effectList = generateImageList("res/Effects/LightningEffect");
    		}
    		else if (character instanceof Boss) {
    			if(((Boss) character).getTurnCount() <= 0) {
    				width = 300;
    				height = 300;
        			effectList = generateImageList("res/Effects/EndExplosionEffect");
    			}
    			else {
        			effectList = generateImageList("res/Effects/ExplosionEffect");
    			}

    		}
        }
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
		if(effectList != null) {
			image = effectList.get(imageIndex);
		}
		return image;
	}
	
	public void setVisible(boolean visible) {
		this.visible = visible;
	}
	
	public boolean getAnimationOver() {
		return animationOver;
	}
	//DISPLAYABLE
	
	public boolean getVisible() {
		return this.visible;
	}
	
	public double getMinX() {
		return centerX - (width / 2);
	}

	public double getMaxX() {
		return centerX + (width / 2);
	}

	public double getMinY() {
		return centerY - (height / 2);
	}

	public double getMaxY() {
		return centerY + (height / 2);
	}

	public double getHeight() {
		return height;
	}

	public double getWidth() {
		return width;
	}

	public double getCenterX() {
		return centerX;
	};

	public double getCenterY() {
		return centerY;
	};
	
	
	public boolean getDispose() {
		return this.dispose;
	}
	
	public void setDispose(boolean dispose) {
		this.dispose = dispose;
	}

	public void update(Universe universe, long actual_delta_time) {
		animateSprite(actual_delta_time);
	}
	
	public void animateSprite(long actual_delta_time) {
		rotationSpeed -= actual_delta_time;
        if (rotationSpeed < 0) {
            if (imageIndex < effectList.size() - 1) {
                imageIndex++;
                rotationSpeed = (long) (ROTATIONSPEED * 0.6);
            }
            else {
            	animationOver = true;
            	if(isPassiveEffect && action.getTarget().getEffectDuration() > 0) {
            		effectList = passiveEffectList;
                	imageIndex = 0;
                	rotationSpeed = ROTATIONSPEED;
            	}
            	else {
                    dispose = true;
            	}

            }          
        }
    }

}
