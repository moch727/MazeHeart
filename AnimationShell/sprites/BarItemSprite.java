import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class BarItemSprite implements DisplayableSprite {

    private double screenX; // Screen coordinates (not logical/world coordinates)
    private double screenY;
    private double width = 600; // Standard inventory slot size
    private double height = 85;
    private boolean visible = true;
    private Image image;

    public BarItemSprite(double screenX, double screenY) {
        this.screenX = screenX;
        this.screenY = screenY;

        try {
            this.image = ImageIO.read(new File("res/Items/BarItem.png"));
        } catch (IOException e) {
            System.out.println("Error loading BarItem image: " + e.toString());
        }
    }

    @Override
    public Image getImage() {
        return image;
    }

    @Override
    public boolean getVisible() {
        return visible;
    }

    public double getScreenX() {
        return screenX;
    }

    public double getScreenY() {
        return screenY;
    }

    @Override
    public double getMinX() {
        return screenX;
    }

    @Override
    public double getMaxX() {
        return screenX + width;
    }

    @Override
    public double getMinY() {
        return screenY;
    }

    @Override
    public double getMaxY() {
        return screenY + height;
    }

    @Override
    public double getHeight() {
        return height;
    }

    @Override
    public double getWidth() {
        return width;
    }

    @Override
    public double getCenterX() {
        return screenX + (width / 2.0);
    }

    @Override
    public double getCenterY() {
        return screenY + (height / 2.0);
    }

    @Override
    public boolean getDispose() {
        return false; // UI element, not disposed
    }

    @Override
    public void setDispose(boolean dispose) {
        // UI element, no disposal logic
    }

	@Override
	public void update(Universe universe, long actual_delta_time) {
		// TODO Auto-generated method stub
		
	}
	
}