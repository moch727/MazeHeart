import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.awt.event.MouseMotionAdapter;

public class MapAnimationFrame extends JFrame {

    protected final int FRAMES_PER_SECOND = 60;
    protected final long REFRESH_TIME = 1000 / FRAMES_PER_SECOND;

    protected static final int STANDARD_SCREEN_HEIGHT = 800;
    protected static final int STANDARD_SCREEN_WIDTH = 1200;
    protected static final int TOOLBAR_HEIGHT = 80;

    protected static int screenHeight = STANDARD_SCREEN_HEIGHT;
    protected static int screenWidth = STANDARD_SCREEN_WIDTH;

    protected int screenOffsetX = screenWidth / 2;
    protected int screenOffsetY = screenHeight / 2;

    protected boolean showScreenGrid = false;
    protected boolean showLogicalGrid = false;
    protected boolean displayTiming = false;

    protected double scale = 3;
    protected double previousScale = scale;
    protected double logicalCenterX = 0;		
    protected double logicalCenterY = 0;

    protected JPanel panel = null;
    protected JButton btnPauseRun;
    protected JLabel lblTop;

    protected boolean stopApplication = false;
    protected boolean stopAnimation = false;
    protected boolean windowClosed = false;

    protected int level = 0;
    protected long total_elapsed_time = 0;
    protected long lastRefreshTime = 0;
    protected long deltaTime = 0;
    protected boolean isPaused = false;

    protected KeyboardInput keyboard = KeyboardInput.getKeyboard();
    protected Universe universe = null;

    protected Animation animation = null;
    protected ArrayList<DisplayableSprite> sprites = null;
    protected ArrayList<Background> backgrounds = null;
    protected Background background = null;

    protected final Color DARK_GRAY = Color.DARK_GRAY;
    protected final Color LIGHT_GRAY = Color.LIGHT_GRAY;
    protected final Color DARK_YELLOW = new Color(128, 128, 0);
    protected final Color YELLOW = Color.YELLOW;

    private BarItemSprite barItemSprite;
    
    private boolean battleFrameCreated = false;
    private BattleAnimationFrame battleFrame;

    public MapAnimationFrame(Animation animation) {
        super("");
        this.setVisible(false);
        
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
  
        screenWidth = (int)size.getWidth();  
        screenHeight = (int)size.getHeight() - TOOLBAR_HEIGHT;

        this.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                frameResized();
            }
        });		
        getContentPane().addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                thisContentPane_mousePressed(e);
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                thisContentPane_mouseReleased(e);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                contentPane_mouseExited(e);
            }
        });

        this.animation = animation;
        this.setFocusable(true);
        this.setSize(screenWidth + 20, screenHeight + 36);
        this.setMinimumSize(new Dimension(screenWidth + 20 - 100, screenHeight + 36 - 100));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);		
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                this_windowClosing(e);
            }
            public void windowClosed(WindowEvent e) {
                this_windowClosed(e);
            }
        });

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent arg0) {
                keyboard.keyPressed(arg0);
            }
            @Override
            public void keyReleased(KeyEvent arg0) {
                keyboard.keyReleased(arg0);
            }
        });
        getContentPane().addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                contentPane_mouseMoved(e);
            }
            @Override
            public void mouseDragged(MouseEvent e) {
                contentPane_mouseMoved(e);
            }
        });

        Container cp = getContentPane();
        cp.setBackground(Color.BLACK);
        cp.setLayout(null);

        panel = new AnimationPanel();
        panel.setLayout(null);
        panel.setSize(screenWidth, screenHeight);
        getContentPane().add(panel, BorderLayout.CENTER);

        btnPauseRun = new JButton("||");
        btnPauseRun.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent arg0) {
                btnPauseRun_mouseClicked(arg0);
            }
        });

        btnPauseRun.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnPauseRun.setBounds(screenWidth - 64, 20, 48, 32);
        btnPauseRun.setFocusable(false);
        getContentPane().add(btnPauseRun);
        getContentPane().setComponentZOrder(btnPauseRun, 0);

        lblTop = new JLabel("Floor: ");
        lblTop.setForeground(Color.WHITE);
        lblTop.setFont(new Font("Consolas", Font.BOLD, 20));
        lblTop.setBounds(16, 22, screenWidth - 16, 30);
        getContentPane().add(lblTop);
        getContentPane().setComponentZOrder(lblTop, 0);
        
        // Initialize the BarItemSprite at the bottom center 
//        double barWidth = 600;
//        double barHeight = 85;
//        double barX = (screenWidth - barWidth) / 2;
//        double barY = screenHeight - barHeight - 10;
//        barItemSprite = new BarItemSprite(barX, barY);
//
//        repositionComponents();
    }
//	
//    protected void repositionComponents() {
//        // Update BarItemSprite position
//        double barWidth = 600;
//        double barHeight = 85;
//        double barX = (screenWidth - barWidth) / 2;
//        double barY = screenHeight - barHeight - 10;
//        barItemSprite = new BarItemSprite(barX, barY);
//        
//        // Reposition inventory items
//        if (universe != null) {
//            ArrayList<DisplayableSprite> inventoryItems = new ArrayList<>();
//            for (DisplayableSprite sprite : universe.getSprites()) {
//                if (sprite instanceof InventoryItemSprite) {
//                    inventoryItems.add(sprite);
//                }
//            }
//            double slotWidth = barWidth / 7.0; // Dynamic slot width based on barWidth
//            for (int i = 0; i < inventoryItems.size(); i++) {
//                double itemX = barX + (i * slotWidth);
//                ((InventoryItemSprite)inventoryItems.get(i)).setScreenX(itemX);
//                ((InventoryItemSprite)inventoryItems.get(i)).setScreenY(barY);
//            }
//        }
//    }

    public void start() {
        System.out.println("start() start");
        Thread thread = new Thread("animation loop") {
            public void run() {
                System.out.println("run() start");
                animationLoop();
                System.out.println("run() complete");
            }
        };

        thread.start();
        animationInitialize();

        System.out.println("start() complete");
    }

    protected void animationInitialize() {
    }

    protected void animationStart() {		
    }

    protected void universeSwitched() {
    	if(universe instanceof ForestUniverse || universe instanceof CaveUniverse1) {
            level++;
    	}


    }

    protected void animationEnd() {
    }

    private void setLocalObjectVariables() {
        universe = animation.getCurrentUniverse();
        sprites = universe.getSprites();
        backgrounds = universe.getBackgrounds();
        this.scale = universe.getScale();
    }

    protected void paintAnimationPanel(Graphics g) {
        // Render the UI sprite (BarItemSprite) in screen coordinates
        if (barItemSprite != null && barItemSprite.getVisible()) {
            g.drawImage(barItemSprite.getImage(), 
                        (int) barItemSprite.getScreenX(), 
                        (int) barItemSprite.getScreenY(), 
                        (int) barItemSprite.getWidth(), 
                        (int) barItemSprite.getHeight(), 
                        null);
        }
        // Render inventory items
        if (universe != null) {
            for (DisplayableSprite sprite : universe.getSprites()) {
                if (sprite instanceof InventoryItemSprite && sprite.getVisible()) {
                    g.drawImage(sprite.getImage(),
                                (int) sprite.getMinX(),
                                (int) sprite.getMinY(),
                                (int) sprite.getWidth(),
                                (int) sprite.getHeight(),
                                null);
                }
            }
        }
    }

    private void animationLoop() {
        System.out.println("animationLoop() start");

        lastRefreshTime = System.currentTimeMillis();		
        universe = animation.getCurrentUniverse();

        animationStart();

        if (stopAnimation == false) {
            this.setVisible(true);
        }

        while (stopAnimation == false && animation.isComplete() == false) {
            universeSwitched();
            animation.acknowledgeUniverseSwitched();			
            setLocalObjectVariables();
            keyboard.reset();
            keyboard.poll();

            while (stopAnimation == false && animation.isComplete() == false && universe.isComplete() == false && animation.getUniverseSwitched() == false) {
                if (displayTiming == true) System.out.println(String.format("animation loop: %10s @ %6d", "sleep", System.currentTimeMillis() % 1000000));

                long target_wake_time = System.currentTimeMillis() + REFRESH_TIME;
                while (System.currentTimeMillis() < target_wake_time) {
                    Thread.yield();

                    try {
                        Thread.sleep(1);
                    } catch(Exception e) {    					
                    } 
                }

                if (displayTiming == true) System.out.println(String.format("animation loop: %10s @ %6d  (+%4d ms)", "wake", System.currentTimeMillis() % 1000000, System.currentTimeMillis() - lastRefreshTime));

                deltaTime = (isPaused ? 0 : System.currentTimeMillis() - lastRefreshTime);
                lastRefreshTime = System.currentTimeMillis();
                total_elapsed_time += deltaTime;

                keyboard.poll();
                handleKeyboardInput();

                animation.update(this, deltaTime);
				
                if(universe instanceof BattleUniverse) {
                	if(battleFrameCreated == false) {
                		battleFrame = new BattleAnimationFrame(((BattleUniverse) universe), screenWidth, screenHeight);
                        getContentPane().add(battleFrame, BorderLayout.CENTER);
                        getContentPane().setComponentZOrder(battleFrame, 0);

                        battleFrameCreated = true;

                	}
                	((BattleUniverse) universe).update(battleFrame, deltaTime);
                	
                }
                else {
                	battleFrameCreated = false;
                }
                
                universe.update(animation, deltaTime);
                
                
                if (displayTiming == true) System.out.println(String.format("animation loop: %10s @ %6d  (+%4d ms)", "logic", System.currentTimeMillis() % 1000000, System.currentTimeMillis() - lastRefreshTime));

                updateControls();

                this.logicalCenterX = universe.getXCenter();
                this.logicalCenterY = universe.getYCenter();

                MouseInput.logicalX = translateToLogicalX(MouseInput.screenX);
                MouseInput.logicalY = translateToLogicalY(MouseInput.screenY);

                this.repaint();
            }
        }

        AudioPlayer.setStopAll(true);
        this.setVisible(false);
        
        if(battleFrame != null) {
        	remove(battleFrame);
        }

        if (windowClosed == false) {
            dispose();

        }

        System.out.println("animationLoop() complete");
    }

    protected void updateControls() {
    	String displayText = String.format("Level %d ", level);
    	
    	if(!(universe instanceof BattleUniverse)) {
        	Player player = null;
        	for(DisplayableSprite sprite : sprites) {
        		if(sprite instanceof Player) {
        			player = (Player) sprite;
        		}
        	}
        	displayText += "Player Health: " + Integer.toString((int)player.getBaseHealth());
            
    	}
    	else {
    		if(universe.getBackgrounds().get(0) instanceof BossBattleBackground) {
    			Boss boss = null;
            	for(DisplayableSprite sprite : sprites) {
            		if(sprite instanceof Boss) {
            			boss = (Boss) sprite;
            			break;
            		}
            	}
            	
            	if(boss != null) {
                	displayText += "Countdown: " + Integer.toString(boss.getTurnCount());
            	}

    		}
    	}
    	
    	this.lblTop.setText(displayText);
    }

    protected void btnPauseRun_mouseClicked(MouseEvent arg0) {
        if (isPaused) {
            isPaused = false;
            this.btnPauseRun.setText("||");
        }
        else {
            isPaused = true;
            this.btnPauseRun.setText(">");
        }
    }

    protected void handleKeyboardInput() {
        if (keyboard.keyDown(KeyboardInput.KEY_F1)) {
            scale *= 1.01;
            previousScale = scale;
            contentPane_mouseMoved(null);
        }
        if (keyboard.keyDown(KeyboardInput.KEY_F2)) {
            scale /= 1.01;
            previousScale = scale;
            contentPane_mouseMoved(null);
        }

        if (keyboard.keyDownOnce(KeyboardInput.KEY_P)) {
            this.showScreenGrid = !this.showScreenGrid;
        }
        if (keyboard.keyDownOnce(KeyboardInput.KEY_L)) {
            this.showLogicalGrid = !this.showLogicalGrid;
        }
    }

    class AnimationPanel extends JPanel {
        public void paintComponent(Graphics g) {	
            if (universe == null) {
                return;
            }

            if (backgrounds != null) {
                for (Background background: backgrounds) {
                    paintBackground(g, background);
                }
            }

            if (sprites != null) {
                for (DisplayableSprite activeSprite : sprites) {
                    DisplayableSprite sprite = activeSprite;
                    // Skip UI elements like InventoryItemSprite and BarItemSprite
                    if (sprite instanceof InventoryItemSprite || sprite instanceof BarItemSprite) {
                        continue;
                    }
                    if (sprite.getVisible()) {
                        if (sprite.getImage() != null) {
                            g.drawImage(sprite.getImage(), translateToScreenX(sprite.getMinX()), translateToScreenY(sprite.getMinY()), scaleLogicalX(sprite.getWidth()), scaleLogicalY(sprite.getHeight()), null);
                        }
                        else {
                            g.setColor(Color.BLUE);
                            g.fillRect(translateToScreenX(sprite.getMinX()), translateToScreenY(sprite.getMinY()), scaleLogicalX(sprite.getWidth()), scaleLogicalY(sprite.getHeight()));
                        }
                    }
                }				
            }
            
//            if (universe instanceof Graph) { //Draw the nodes and the links between them
//            	
//	    		Graph graph = (Graph)universe;
//	
//	
//	    		for (Node sprite: graph.getNodes()) {
//	    			Node city = (Node)sprite;
//	    			int size = 20; // (int) (city.size * scale);
//	    			g.setColor(Color.RED);
//	    			g.fillOval(translateToScreenX(city.getCenterX()) - size / 2, translateToScreenY(city.getCenterY()) - size / 2, (int)(size), (int)(size));				
//	    			Graphics2D g2 = (Graphics2D) g;
//	    			g.setColor(Color.WHITE);
//	    			g.setFont(new Font("Tahoma", Font.BOLD, 12));
//	    		    g2.drawString(city.name, translateToScreenX(city.getCenterX()) + 8, translateToScreenY(city.getCenterY()));
//	
//	    			g.setColor(Color.GRAY);
//	    		    g2.setStroke(new BasicStroke(5));				
//	    			for (Node neighbour: city.neighbourNodes) {
//	    			    g2.drawLine(translateToScreenX(city.getCenterX()), translateToScreenY(city.getCenterY()), translateToScreenX(neighbour.getCenterX()), translateToScreenY(neighbour.getCenterY()));
//	    				
//	    			}
//	            	
//	            }
//            }
            
            drawScreenGrid(g);
            drawLogicalGrid(g);

            paintAnimationPanel(g);

            if (displayTiming == true) System.out.println(String.format("animation loop: %10s @ %6d  (+%4d ms)", "interface", System.currentTimeMillis() % 1000000, System.currentTimeMillis() - lastRefreshTime));
        }
		
        private void drawScreenGrid(Graphics g) {
            if (showScreenGrid) {
                Graphics2D g2 = (Graphics2D) g;				
                for (int x = 0; x <= screenWidth; x+=50) {
                    if (x % 100 == 0) {
                        g.setColor(Color.GRAY);						
                    } else {
                        g.setColor(Color.DARK_GRAY);						
                    }			
                    g.drawLine(x, 0, x, screenHeight);
                    g2.drawString(String.format("%3d", x),
                            x,
                            15);
                }
                for (int y = 0; y <= screenHeight; y+= 50) {
                    if (y % 100 == 0) {
                        g.setColor(Color.GRAY);						
                    } else {
                        g.setColor(Color.DARK_GRAY);						
                    }
                    g.drawLine(0, y, screenWidth, y);
                    g2.drawString(String.format("%3d", y),
                            0,
                            y);
                }
            }
        }
	
        private void drawLogicalGrid(Graphics g) {
            if (showLogicalGrid) {
                Graphics2D g2 = (Graphics2D) g;
                int minX = (int) (Math.floor(translateToLogicalX(0) / 50) * 50);
                int minY = (int) (Math.floor(translateToLogicalY(0) / 50) * 50);
                int maxX = (int) (Math.floor(translateToLogicalX(screenWidth) / 50) * 50);
                int maxY = (int) (Math.floor(translateToLogicalY(screenHeight) / 50) * 50);
                int midX = (minX + maxX) / 2;
                int midY = (minY + maxY) / 2;

                for (int x = minX; x <= maxX; x+=50) {
                    if (x % 100 == 0) {
                        g.setColor(YELLOW);						
                    } else {
                        g.setColor(DARK_YELLOW);						
                    }					
                    g.drawLine(translateToScreenX(x) , 0, translateToScreenX(x), screenHeight);
                    g2.drawString(String.format("%5d", x),
                            translateToScreenX(x),
                            15);
                }
                for (int y = minY; y <= maxY; y+= 50) {
                    if (y % 100 == 0) {
                        g.setColor(YELLOW);						
                    } else {
                        g.setColor(DARK_YELLOW);						
                    }
                    g.drawLine(0, translateToScreenY(y), screenWidth, translateToScreenY(y));
                    g2.drawString(String.format("%5d", y),
                            0,
                            translateToScreenY(y));
                }						
            }
        }

        private void paintBackground(Graphics g, Background background) {
            if ((g == null) || (background == null)) {
                return;
            }

            double logicalLeft = (logicalCenterX  - (screenOffsetX / scale) - background.getShiftX());
            double logicalTop =  (logicalCenterY - (screenOffsetY / scale) - background.getShiftY()) ;

            int row = background.getRow((int)(logicalTop - background.getShiftY() ));
            int col = background.getCol((int)(logicalLeft - background.getShiftX() ));
            Tile tile = background.getTile(col, row);

            boolean rowDrawn = false;
            boolean screenDrawn = false;
            while (screenDrawn == false) {
                while (rowDrawn == false) {
                    tile = background.getTile(col, row);
                    if (tile.getWidth() <= 0 || tile.getHeight() <= 0) {
                        g.setColor(Color.GRAY);
                        g.fillRect(0,0, screenWidth, screenHeight);					
                        rowDrawn = true;
                        screenDrawn = true;						
                    }
                    else {
                        Tile nextTile = background.getTile(col+1, row+1);
                        int width = translateToScreenX(nextTile.getMinX()) - translateToScreenX(tile.getMinX());
                        int height = translateToScreenY(nextTile.getMinY()) - translateToScreenY(tile.getMinY());
                        g.drawImage(tile.getImage(), translateToScreenX(tile.getMinX() + background.getShiftX()), translateToScreenY(tile.getMinY() + background.getShiftY()), width, height, null);
                    }					
                    if (translateToScreenX(tile.getMinX() + background.getShiftX() + tile.getWidth()) > screenWidth || tile.isOutOfBounds()) {
                        rowDrawn = true;
                    }
                    else {
                        col++;
                    }
                }
                if (translateToScreenY(tile.getMinY() + background.getShiftY() + tile.getHeight()) > screenHeight || tile.isOutOfBounds()) {
                    screenDrawn = true;
                }
                else {
                    col = background.getCol(logicalLeft);
                    row++;
                    rowDrawn = false;
                }
            }
        }				
    }

    protected int translateToScreenX(double logicalX) {
        return screenOffsetX + scaleLogicalX(logicalX - logicalCenterX);
    }		
    protected int scaleLogicalX(double logicalX) {
        return (int) Math.round(scale * logicalX);
    }
    protected int translateToScreenY(double logicalY) {
        return screenOffsetY + scaleLogicalY(logicalY - logicalCenterY);
    }		
    protected int scaleLogicalY(double logicalY) {
        return (int) Math.round(scale * logicalY);
    }

    protected double translateToLogicalX(int screenX) {
        double offset = screenX - screenOffsetX;
        return (offset / scale) + (universe != null ? universe.getXCenter() : 0);
    }
    protected double translateToLogicalY(int screenY) {
        double offset = screenY - screenOffsetY;
        return (offset / scale) + (universe != null ? universe.getYCenter() : 0);		
    }

    protected void contentPane_mouseMoved(MouseEvent e) {
        Point point = this.getContentPane().getMousePosition();
        if (point != null) {
            MouseInput.screenX = point.x;		
            MouseInput.screenY = point.y;
            MouseInput.logicalX = translateToLogicalX(MouseInput.screenX);
            MouseInput.logicalY = translateToLogicalY(MouseInput.screenY);
        }
        else {
            MouseInput.screenX = -1;		
            MouseInput.screenY = -1;
            MouseInput.logicalX = Double.NaN;
            MouseInput.logicalY = Double.NaN;
        }
    }

    protected void thisContentPane_mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            MouseInput.leftButtonDown = true;
        } else if (e.getButton() == MouseEvent.BUTTON3) {
            MouseInput.rightButtonDown = true;
        }
    }
    protected void thisContentPane_mouseReleased(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            MouseInput.leftButtonDown = false;
        } else if (e.getButton() == MouseEvent.BUTTON3) {
            MouseInput.rightButtonDown = false;
        }
    }

    protected void frameResized() {
        if (this.panel == null) {
            return;
        }

        int newHeight = this.getBounds().height - 36;
        int newWidth = this.getBounds().width - 20;

        double heightScale = (double)newHeight / STANDARD_SCREEN_HEIGHT;
        double widthScale = (double)newWidth / STANDARD_SCREEN_WIDTH;

        if (heightScale > widthScale) {
            this.scale = previousScale * heightScale;
        } else {
            this.scale = previousScale * widthScale;            
        }

        this.panel.setSize(this.getBounds().width - 20, this.getBounds().height - 36);

        this.screenHeight = newHeight;
        this.screenWidth = newWidth;
        screenOffsetX = screenWidth / 2;
        screenOffsetY = screenHeight / 2;
        
//        repositionComponents();        
    }

    protected void this_windowClosing(WindowEvent e) {
        System.out.println("AnimationFrame.windowClosing()");
        stopAnimation = true;
        windowClosed = true;
    }

    protected void this_windowClosed(WindowEvent e) {
        System.out.println("AnimationFrame.windowClosed()");
        stopAnimation = true;
        windowClosed = true;
    }
    protected void contentPane_mouseExited(MouseEvent e) {
        contentPane_mouseMoved(e);
    }
	
    public boolean getStopApplication() {
        return stopApplication;
    }

    public boolean getStopAnimation() {
        return stopAnimation;
    }

    public boolean getWindowClosed() {
        return windowClosed;
    }
}