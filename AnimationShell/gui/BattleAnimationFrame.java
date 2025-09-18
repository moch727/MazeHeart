import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class BattleAnimationFrame extends JPanel{
	
    private final long ROTATIONSPEED = 60;
    private long rotationSpeed;
    
    private BattleUniverse universe;
    
    private Action playerAction;
    private boolean isPlayerTurn = false;
    private boolean returnAction = false;
    
    private ArrayList<JButton> buttons = new ArrayList<JButton>();
    
    private JButton diceButton;
    private int diceValue = -1;
    private ArrayList<Image> diceAnimation = new ArrayList<Image>();
    private ArrayList<Image> diceThrow = new ArrayList<Image>();
    private ArrayList<Image> diceResult = new ArrayList<Image>();
    
    private JLabel playerHealthText;
    private int startPlayerHealth;
    
    private JLabel enemyHealthText;
    private int startEnemyHealth;
    
    private boolean canAnimate = false;
    private int imageIndex;

    private JButton promptButton;
    private boolean next;
    
    private ActionType selectedDiceAction;
    
    public BattleAnimationFrame(BattleUniverse universe, int width, int height) {
    	this.universe = universe;
    	setSize(width, height);
        setLayout(null);
		setOpaque(false);
        
		diceThrow = generateImageList("res/Dice/DiceThrow");

		addBattleInterface();
	}
    
    private ArrayList<Image> generateImageList(String directory) {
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
    
    public boolean getNext() {
    	return next;
    }
    
    public void setPromptText(String text) {
    	promptButton.setText(text);
    }
    
    public void addBattleInterface() {
        Image panel = null;
        try {
            panel = ImageIO.read(new File("res/ActionSelect.png"));
           
        } catch (IOException e) {
            e.printStackTrace();
        }
        Image scaledImage = resizeImage(panel, 800, 200);
        
        //370, 500, 800, 300
        
        promptButton = new JButton("What will you do?" , new ImageIcon(scaledImage));
        promptButton.setForeground(Color.WHITE);
        promptButton.setBounds((int)(this.getWidth()/4.2), (int)(this.getHeight()/1.8), 800, 300);
        promptButton.setBorderPainted(false);
        promptButton.setContentAreaFilled(false);
        promptButton.setOpaque(false);
        promptButton.setFocusable(false);
        
        promptButton.setHorizontalTextPosition(JLabel.CENTER);
        promptButton.setVerticalTextPosition(JLabel.TOP);
        
        add(promptButton);
        setComponentZOrder(promptButton, 0);

        Image diceImage = null;
        try {
            diceImage = ImageIO.read(new File("res/Dice/DiceThrow/DiceThrow0.png"));
           
        } catch (IOException e) {
            e.printStackTrace();
        }
		//730 610, 80, 80 
        diceButton = addInteractButtons(null, promptButton.getX() + (int)(promptButton.getWidth()/2.2), promptButton.getY()+(promptButton.getHeight()/3), 80, 80);
        diceButton.setIcon(new ImageIcon(diceImage));
        diceButton.setVerticalAlignment(SwingConstants.BOTTOM);
        diceButton.setVisible(false);
        
        JButton attackButton = addInteractButtons("Attack", promptButton.getX()+(promptButton.getWidth()/10), promptButton.getY()+(promptButton.getHeight()/3), 100, 30);
        buttons.add(attackButton);
        
        JButton defendButton = addInteractButtons("Defend", attackButton.getX(), attackButton.getY() + 50, attackButton.getWidth(), attackButton.getHeight());
        buttons.add(defendButton);
        
        JButton runButton = addInteractButtons("Run", defendButton.getX(), defendButton.getY() + 50, attackButton.getWidth(), attackButton.getHeight());
        buttons.add(runButton);
        
        
        playerHealthText = new JLabel();
        startPlayerHealth = (int)(((CharacterSprite) universe.getPlayer()).getHealth());
        
        playerHealthText.setText(String.format("Player : %d/%d", startPlayerHealth, startPlayerHealth));
        playerHealthText.setBounds(promptButton.getX() + (int)(promptButton.getWidth()/1.4), promptButton.getY(), 800, 200);
        add(playerHealthText);
        setComponentZOrder(playerHealthText, 0);
        
        enemyHealthText = new JLabel();
        startEnemyHealth = (int)(((CharacterSprite)universe.getSprites().get(1)).getHealth());
        
        enemyHealthText.setText(universe.getSprites().get(1).getClass().getName() + String.format(" : %d/%d", startEnemyHealth, startEnemyHealth));
        enemyHealthText.setBounds(playerHealthText.getX(), playerHealthText.getY() + 30, 800, 200);
        add(enemyHealthText);
        setComponentZOrder(enemyHealthText, 0);
    }
	
    private JButton addInteractButtons(String text, int x, int y, int width, int height) {
        JButton newButton = new JButton(text);
        newButton.setBackground(getForeground());
        newButton.setBorderPainted(false); //Remove to check where box is
        newButton.setContentAreaFilled(false);
        newButton.setOpaque(false);
        newButton.setBounds(x, y, width, height);
        newButton.setFocusable(false);
        add(newButton);
        setComponentZOrder(newButton, 0);
       
 		return newButton;
    }
	
    public void update(long actual_delta_time) {
    	promptClicked();
    	
    	if(!isPlayerTurn && universe.getCurrentCharacter() instanceof Player) { //check if enemy turn to player turn?
    		for(JButton button : buttons) {
                button.setVisible(true);
            }
    		promptButton.setVisible(true);
    	}
    	
    	isPlayerTurn = (universe.getCurrentCharacter() instanceof Player);
    	
    	if(!isPlayerTurn) { //disable all action components
            for(JButton button : buttons) {
                button.setVisible(false);
            }
            diceButton.setVisible(false);
    	}
    	
        if(canAnimate) {
    		animate(actual_delta_time, diceAnimation.size());
    		diceButton.setIcon(new ImageIcon(diceAnimation.get(imageIndex)));
        }
        
        displayHealth();
    }
    
    public void promptClicked() {
    	if(promptButton.getModel().isPressed() && !next) {
    		next = true;
        	if(isPlayerTurn) {
        		returnAction = true;
        	}
        }
    	else {
    		next = false;
    	}
    }
    
    public Action selectAction() {
        JButton buttonPressed = null;
		
        for(JButton button : buttons) { //Check which buttons were pressed
            if(button.getModel().isPressed()) {
                buttonPressed = button;
                break;
            }
        }
        if(buttonPressed == null) {
        	if(diceButton.getModel().isPressed()) {
            	buttonPressed = diceButton;
            }
        }

        if(buttonPressed != null) {
            if(buttonPressed == diceButton) {
                if(!canAnimate && diceValue < 0) {
                    Random random = new Random();
                    diceValue = random.nextInt(6) + 1;
//                    diceValue = 6; //TODO for testing
                    
                    diceResult = generateImageList("res/Dice/Dice" + Integer.toString(diceValue));
                    
                    diceAnimation.addAll(diceThrow);
                    diceAnimation.addAll(diceResult);
                    
                    diceButton.setBounds(promptButton.getX() + (int)(promptButton.getWidth()/2.2), (int)(promptButton.getY() * 0.9), 80, 220);
                    
                    canAnimate = true;
                }
            }
            else {
                for(JButton button : buttons) {
                    button.setVisible(false);
                }
				
                diceButton.setVisible(true);
                
                if(buttonPressed.getText() == "Attack") {
                    selectedDiceAction = ActionType.ATTACK;
                }
                else if(buttonPressed.getText() == "Defend") {
                    selectedDiceAction = ActionType.DEFEND;
                }
                else if(buttonPressed.getText() == "Run") {
                    selectedDiceAction = ActionType.RUN;
                }
            }
        }
        
        if(returnAction) {
        	return playerAction;
        }
        else {
        	return null;
        }
    }
    
    public void manageAction() {
    	if(universe.getAction().getOwner() instanceof Player) {
    		resetFrame();
    	}
    }
    
    private void animate(long actual_delta_time, int size) {
        rotationSpeed -= actual_delta_time;
        if (rotationSpeed < 0) {
            if (imageIndex < (size - 1)) {
                imageIndex++;
                rotationSpeed = (long) (ROTATIONSPEED * 0.6);
            }
            else {
            	if(diceValue > 0) {
            		promptButton.setVisible(true);
            		
            		if(selectedDiceAction == ActionType.RUN) {
            			if(diceValue == 6) {
            				promptButton.setText("You were successful!");
            			}
            			else {
            				promptButton.setText("You failed to run...");
            			}
            		}
            		else {
                        promptButton.setText(String.format("You got a %d!", diceValue));
            		}

                    
                    if(selectedDiceAction == ActionType.ATTACK) {
                        playerAction = new Action(ActionType.ATTACK, (1 + ((double)diceValue/10)), 0, null, null, 0); //create multiplier for attack
                    }
                    else if(selectedDiceAction == ActionType.DEFEND) {
                        playerAction = new Action(ActionType.DEFEND, 0, (double)diceValue/10, null, null, 0); //create multiplier for defense
                    }
                    else if(selectedDiceAction == ActionType.RUN) {
                        playerAction = new Action(ActionType.RUN, 0, diceValue, null, null, 0); //create multiplier for defense
                    }

            	}
                canAnimate = false;
            }          
        }
    }
    
    public void resetFrame() {
        imageIndex = 0;
        rotationSpeed = ROTATIONSPEED;

		diceButton.setIcon(new ImageIcon(diceAnimation.get(0)));
        diceAnimation.clear();
        
        diceValue = -1;
        diceButton.setVisible(false);
        
    	returnAction = false;
    	playerAction = null;
    }
    
    private void displayHealth() {
    	int playerHealth = (int)(((CharacterSprite)universe.getPlayer()).getHealth());
    	int enemyHealth = (int)(((CharacterSprite)universe.getSprites().get(1)).getHealth());
    	
        playerHealthText.setText(String.format("Player : %d/%d", playerHealth, startPlayerHealth));
        enemyHealthText.setText(universe.getSprites().get(1).getClass().getName() +String.format(" : %d/%d", enemyHealth, startEnemyHealth));
    }
    
    private Image resizeImage(Image image, int width, int height) {
        Image resizedImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return resizedImage;
    }
	
}
