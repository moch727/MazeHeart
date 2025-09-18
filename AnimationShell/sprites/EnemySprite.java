import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javax.imageio.ImageIO;

public class EnemySprite extends CharacterSprite {

	private final double VELOCITY = 210;

	protected ArrayList<Action> actionList = new ArrayList<Action>();
	private Action previousAction;
	private int actionRepeated = 0;
	private Universe universe = null;
	private ArrayList<Node> nodes = new ArrayList<Node>();
	private PathFinder pathfinder = null;
	private ArrayList<Node> currentPath = new ArrayList<Node>();
	private ArrayList<Node> nextPath = new ArrayList<Node>();
	private Node nextNode = null;
	private Node goalNode = null;
	private long elapsedTime = 0;



	private Direction direction = Direction.RIGHT;

	private String name;

	public EnemySprite(double centerX, double centerY, double height, double width, long rotationSpeed,  ArrayList<Node> nodes, Universe universe) {
		super(centerX, centerY, height, width, rotationSpeed, universe);
		this.name = name;
		this.universe = universe;
		
		if(nodes != null) {
			this.nodes = nodes;

			pathfinder = new PathFinder(0, false, false, false, 5000);
			getGoalNode();

			startPathFinding();
		}


	}

	public EnemySprite(double centerX, double centerY, long rotationSpeed) {
		super(centerX, centerY, rotationSpeed);

		pathfinder = new PathFinder(0, false, false, false, 5000);
		getGoalNode();

		startPathFinding();
	}

	public Action chooseAction() {
		Action actionChosen = null;
		
		Random random = new Random();
		actionChosen = actionList.get(random.nextInt(actionList.size()));


//		if(previousAction != null) {
//			if(actionChosen == previousAction) {
//				if(actionRepeated > 1) {
//					while(actionChosen != previousAction) {
//						actionChosen = actionList.get(random.nextInt(actionList.size()));
//					}
//					actionRepeated = 0;
//				}
//				else {
//					actionRepeated++;
//				}
//			}
//		}
//		previousAction = actionChosen; //Implement if more than two attacks

		Action newAction = new Action(actionChosen.getActionType(), actionChosen.getDamage(), actionChosen.getEffectPercent(), this, null, actionChosen.getTurnPenalty());

		return newAction;
	}
	protected void startPathFinding() {

		Thread calculationThread = new Thread()
		{
			public void run()
			{
				while (dispose == false) {

					//if the next path is non-zero length, it has not yet been made the current path
					while (nextPath.size() > 0) {
						//allow other threads (i.e. the Swing thread) to do its work
						Thread.yield();

						try {
							Thread.sleep(100);
						}
						catch(Exception e) {    					
						} 
					}
					Node lastNode = null;
					
					if(currentPath.size() > 1) {
						lastNode = currentPath.get(currentPath.size()-1);
					}
					else if(currentPath.size() == 1){
						lastNode = currentPath.get(0);
					}
					
//					if(lastNode == null) {
//						System.out.println("null");
//					}
					Node startNode = currentPath.size() > 0 ?  lastNode : getNearestNode(); //currentPath.getLast() //currentPath.get(currentPath.size()-1)
					getGoalNode();

					if (startNode != goalNode) {
//						printLogEntry(String.format("start search:  %2s to %2s", startNode.toString(),goalNode.toString() ));

						pathfinder.findAPathPrioritizeProgression(startNode, goalNode);
						ArrayList<Node> tempPath = (ArrayList<Node>) pathfinder.optimalPath.clone();
						//						truncatePath(tempPath, SEARCH REFRESH TIME + 500);
//						printLogEntry("end search; next path = " + tempPath.toString());
						nextPath = tempPath;
					}
					else {
						//						printLogEntry(String.format("current path size: %3d; next path size: %3d", currentPath.size(), nextPath.size()));
						
					}

					if (universe != null) {
						dispose = universe.isComplete();
					}
				}


			}


		};

		calculationThread.start();

	}
	public void getGoalNode() {

		//		goalNode = getNearestNodeToPlayer();
		if (universe != null) {
			Node node = ((Universe)universe).getGoalNode();
			if (node != goalNode) {
				goalNode = node;
			}			
		}			

			if (goalNode == null) {
				goalNode = nodes.get(nodes.size() - 1);
			}

		}
	
	public Direction getDirection() {
		return direction;
	}

	public void setDirection(Direction direction) {
		this.direction = direction;

	}

	public void moveEnemy(long actual_delta_time) {

		elapsedTime += actual_delta_time;

		getGoalNode();

		if (nextNode == null) {
			//if current path is empty, load next path
			if (currentPath.size() == 0) {
				if (nextPath.size() != 0) {
					currentPath.addAll(nextPath);
					//					printLogEntry("new path = "+ nextPath.toString());
					nextPath.clear();
				}
			}
			//if there actually is a next node
			if (currentPath.size() != 0) {
				nextNode = currentPath.get(0);
				currentPath.remove(0);
				//				printLogEntry("next node = "+ nextNode.name);
			}
		}
		if (nextNode != null) {

			//check whether next node has been reached

			double deltaX =  nextNode.getCenterX() - this.getCenterX();
			double deltaY =  nextNode.getCenterY() - this.getCenterY();

			if ((Math.abs(nextNode.getCenterX() - this.getCenterX()) < 5)
					&& (Math.abs(nextNode.getCenterY() - this.getCenterY()) < 5)) {
				//within range of the destination, so move to the next destination
				//				printLogEntry("reached node: "+ nextNode.name);
				if (currentPath.size() > 0) {
					nextNode = currentPath.get(0);
					currentPath.remove(0);
					//					printLogEntry("next node = "+ nextNode.name);
				}
				else {
					nextNode = null;
				}
			}
		}

		if (nextNode == null) {
			this.setDirection(Direction.STOP);
		}
		else {
			double deltaX =  nextNode.getCenterX() - this.getCenterX();
			double deltaY =  nextNode.getCenterY() - this.getCenterY();
			if ( Math.abs(deltaX) > Math.abs(deltaY)) {
				//need to travel further in x dimension, so left or right
				if (deltaX < 0) {
					this.setDirection(Direction.LEFT);
				}
				else {
					this.setDirection(Direction.RIGHT);					
				}
			}
			else {
				//need to travel further in y dimension, so up or down
				if (deltaY < 0) {
					this.setDirection(Direction.UP);
				}
				else {
					this.setDirection(Direction.DOWN);					
				}
			}
		}						


		switch (direction) {
		case UP:
			this.centerY  -= actual_delta_time * 0.001 * VELOCITY;
			break;
		case DOWN:
			this.centerY  += actual_delta_time * 0.001 * VELOCITY;
			break;
		case LEFT:
			this.centerX -= actual_delta_time * 0.001 * VELOCITY;
			break;
		case RIGHT:
			this.centerX += actual_delta_time * 0.001 * VELOCITY;
			break;
		}
	}
	/* 
	 * calculate which node is most proximate to current position
	 */
	public Node getNearestNode() {

		Node nearestNode = null;
		double distanceToNearest = Double.MAX_VALUE;
		for (Node nextNode : nodes) {
			double deltaX =  nextNode.getCenterX() - this.getCenterX();
			double deltaY =  nextNode.getCenterY() - this.getCenterY();
			double distanceToNext = Math.sqrt(deltaX * deltaX + deltaY + deltaY);
			if (distanceToNext < distanceToNearest) {
				nearestNode = nextNode;
				distanceToNearest = distanceToNext;
			}
		}
		return nearestNode;
	}

	//	public Node getNearestNodeToPlayer() {
	//
	//		if (Player.thePlayer != null) {
	//			
	//			Node nearestNode = null;
	//			double distanceToNearest = Double.MAX_VALUE;
	//			for (Node nextNode : nodes) {
	//				double deltaX =  nextNode.getCenterX() - Player.thePlayer.getCenterX();
	//				double deltaY =  nextNode.getCenterY() - Player.thePlayer.getCenterY();
	//				double distanceToNext = Math.sqrt(deltaX * deltaX + deltaY + deltaY);
	//				if (distanceToNext < distanceToNearest) {
	//					nearestNode = nextNode;
	//					distanceToNearest = distanceToNext;
	//				}
	//			}
	//			return nearestNode;
	//		}
	//		else {
	//			return null;			
	//		}
	//	}
	//	
	private void printLogEntry(String entry) {
		System.out.println(String.format("time = %3d.%03d; name = %8s; thread = %8s;",elapsedTime / 1000, elapsedTime % 1000, this.name, Thread.currentThread().getName(), goalNode.toString())
				+ entry);

	}

}
