
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.Random;
import java.util.ArrayList;

public class BagItemSprite implements DisplayableSprite {

    private double centerX;
    private double centerY;
    private double width = 20;
    private double height = 20;
    private boolean dispose = false;
    private Image image;
    private boolean visible = true;
    
    private static ArrayList<DisplayableSprite> spritesToAdd = new ArrayList<>();

    private static final String[] ITEMS = {
        "res/Items/BowItem.png",
        "res/Items/ShieldItem.png",
        "res/Items/SwordItem.png"
    };
    private static final String[] Heal = {
            "res/Items/HealItem.png"
    };

    public BagItemSprite(double centerX, double centerY) {
        this.centerX = centerX;
        this.centerY = centerY;
        try {
            this.image = ImageIO.read(new File("res/Items/BagItem.png"));
        } catch (IOException e) {
            System.out.println("Error loading BagItem image: " + e.toString());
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

    @Override
    public double getMinX() {
        return centerX - (width / 2.0);
    }

    @Override
    public double getMaxX() {
        return centerX + (width / 2.0);
    }

    @Override
    public double getMinY() {
        return centerY - (height / 2.0);
    }

    @Override
    public double getMaxY() {
        return centerY + (height / 2.0);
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
        return centerX;
    }

    @Override
    public double getCenterY() {
        return centerY;
    }

    @Override
    public boolean getDispose() {
        return dispose;
    }

    @Override
    public void setDispose(boolean dispose) {
        this.dispose = dispose;
        if (dispose) {
            this.visible = false;
        }
    }

    public void update(Universe universe, long actual_delta_time) {
        for (DisplayableSprite sprite : universe.getSprites()) {
            if (sprite instanceof Player) {
                if (CollisionDetection.pixelBasedOverlaps(this, sprite)) {
                    this.setDispose(true);
                    // Prepare random item to add to inventory
                    Random random = new Random();
                    String randomItem = ITEMS[random.nextInt(ITEMS.length)];
                    String heal = Heal[Heal.length - 1];
                    // Calculate position for the new inventory item dynamically
                    double barWidth = 600;
                    double barHeight = 85;
                    double barX = (MapAnimationFrame.screenWidth - barWidth) / 2;
                    double barY = MapAnimationFrame.screenHeight - barHeight - 10;
                    double slotWidth = barWidth / 7.0;
                    int slotIndex = getAvailableSlot(universe);
                    if (slotIndex >= 0) {
                        double itemX = barX + (slotIndex * slotWidth);
                        InventoryItemSprite itemSprite = new InventoryItemSprite(itemX, barY, randomItem);
                        InventoryItemSprite healSprite = new InventoryItemSprite(itemX + 85, barY, heal);
                        spritesToAdd.add(itemSprite);
                        spritesToAdd.add(healSprite);
                    }
                }
            }
        }
        // Add new sprites after iteration
        for (DisplayableSprite sprite : spritesToAdd) {
            universe.getSprites().add(sprite);
        }
    }

    private int getAvailableSlot(Universe universe) {
        int[] slots = new int[7]; // Track occupied slots
        for (DisplayableSprite sprite : universe.getSprites()) {
            if (sprite instanceof InventoryItemSprite) {
                double x = sprite.getMinX();
                double barWidth = 600;
                double barX = (MapAnimationFrame.screenWidth - barWidth) / 2;
                double slotWidth = barWidth / 7.0;
                int slot = (int) ((x - barX) / slotWidth);
                if (slot >= 0 && slot < 7) {
                    slots[slot] = 1;
                }
            }
        }
        for (int i = 0; i < 7; i++) {
            if (slots[i] == 0) {
                return i;
            }
        }
        return -1; // No available slots
    }
}