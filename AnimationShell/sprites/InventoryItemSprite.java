import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class InventoryItemSprite implements DisplayableSprite {
    private double screenX;
    private double screenY;
    private double width = 85; // 1/7 of BarItemSprite width (600/7 ≈ 85)
    private double height = 85; // Matches BarItemSprite height
    private boolean visible = true;
    private Image image;

    public InventoryItemSprite(double screenX, double screenY, String imagePath) {
        this.screenX = screenX;
        this.screenY = screenY;
        try {
            this.image = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            System.out.println("Error loading inventory item image: " + e.toString());
        }
    }

    public void setScreenX(double screenX) {
        this.screenX = screenX;
    }

    public void setScreenY(double screenY) {
        this.screenY = screenY;
    }

    @Override
    public Image getImage() {
        return image;
    }

    @Override
    public boolean getVisible() {
        return visible;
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
        return false;
    }

    @Override
    public void setDispose(boolean dispose) {
        // UI element, no disposal logic
    }

    @Override
    public void update(Universe universe, long actual_delta_time) {
        // No update logic needed for inventory items
    }
}