import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class ForestBackground implements Background {

	protected static int TILE_HEIGHT = 50;
	protected static  int TILE_WIDTH = 50;
	private Image path;
	private Image tree;
	private Image grass;
	private Image side;
	private Image cornerBR;
	private Image cornerBL;
	private Image cornerTL;
	private Image cornerTR;
	private Image left;
	private Image right;
	private Image FourWay;
	private int maxCols = 0;
	private int maxRows = 0;
	private int map[][] = null;

	CaveEntrance cave = null;
	EnemySprite enemy = null;
	BagItemSprite bagItem = null;

	public ForestBackground() {
		try {
			this.tree = ImageIO.read(new File("res/Forest/PineTree.png"));
			this.path = ImageIO.read(new File("res/Forest/GPathway.png"));
			this.grass = ImageIO.read(new File("res/Forest/Grass.png"));
			this.side = ImageIO.read(new File("res/Forest/SidePath.png"));
			this.cornerBR = ImageIO.read(new File("res/Forest/BRCorner.png"));
			this.cornerBL = ImageIO.read(new File("res/Forest/BLCorner.png"));
			this.cornerTL = ImageIO.read(new File("res/Forest/TLCorner.png"));
			this.cornerTR = ImageIO.read(new File("res/Forest/TRCorner.png"));
			this.left = ImageIO.read(new File("res/Forest/LOpeningPath.png"));
			this.right = ImageIO.read(new File("res/Forest/ROpeningPath.png"));
			this.FourWay = ImageIO.read(new File("res/Forest/4WayPath.png"));
			
			map = CSVReader.importFromCSV("res/Forest/ForestMap.csv");			
		}
		catch (IOException e) {
			//System.out.println(e.toString());
		}
		maxRows = map.length - 1;
		maxCols = map[0].length - 1;

		this.cave = getEntrance();
	}
	
	@Override
	public Tile getTile(int col, int row) {
		Image image = null;

		if (row < 0 || row > maxRows || col < 0 || col > maxCols) {
			image = null;
		}
		else if (map[row][col] == 0) {
			image = path;
		}
		else if (map[row][col] == 1) {
			image = tree;
		}
		else if (map[row][col] == 2) {
			image = grass;
		}
		else if (map[row][col] == 3) {
			image = side;
		}
		else if (map[row][col] == 4) {
			image = cornerBR;
		}
		else if (map[row][col] == 5) {
			image = cornerBL;
		}
		else if (map[row][col] == 6) {
			image = cornerTL;
		}
		else if (map[row][col] == 7) {
			image = cornerTR;
		}
		else if (map[row][col] == 8) {
			image = left;
		}
		else if (map[row][col] == 9) {
			image = right;
		}
		else if (map[row][col] == 10) {
			image = FourWay;
		}
		else if (map[row][col] == 11) {
			image = path;
		}
		else if (map[row][col] == 12 || map[row][col] == 13) {
			image = side;
		}
		else {
			image = null;
		}

		int x = (col * TILE_WIDTH);
		int y = (row * TILE_HEIGHT);

		Tile newTile = new Tile(image, x, y, TILE_WIDTH, TILE_HEIGHT, false);

		return newTile;
	}

	public int getCol(double x) {
		int col = 0;
		if (TILE_WIDTH != 0) {
			col = (int) (x / TILE_WIDTH);
			if (x < 0) {
				return col - 1;
			}
			else {
				return col;
			}
		}
		else {
			return 0;
		}
	}

	public int getRow(double y) {
		int row = 0;

		if (TILE_HEIGHT != 0) {
			row = (int) (y / TILE_HEIGHT);
			if (y < 0) {
				return row - 1;
			}
			else {
				return row;
			}
		}
		else {
			return 0;
		}
	}

	public double getShiftX() {
		return 0;
	}

	public double getShiftY() {
		return 0;
	}

	public void setShiftX(double shiftX) {

	}

	public void setShiftY(double shiftY) {

	}


	public void update(Universe universe, long actual_delta_time) {


	}
	public ArrayList<DisplayableSprite> getBarriers() {
		ArrayList<DisplayableSprite> barriers = new ArrayList<DisplayableSprite>();
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 1) {
					barriers.add(new BarrierSprite(col * TILE_WIDTH, row * TILE_HEIGHT, (col + 1) * TILE_WIDTH, (row + 1) * TILE_HEIGHT));
				}
			}
		}
		return barriers;
	}
	
	public ArrayList<DisplayableSprite> getSpawn() {
		ArrayList<DisplayableSprite> spawns = new ArrayList<DisplayableSprite>();
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 11) {
					spawns.add(new SpawnSprite(col * TILE_WIDTH, row * TILE_HEIGHT, (col + 1) * TILE_WIDTH, (row + 1) * TILE_HEIGHT));
				}
			}
		}
		return spawns;
	}
	private CaveEntrance getEntrance() {
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 12) {					
					return new CaveEntrance(col * TILE_WIDTH, row * TILE_HEIGHT, (col + 1) * TILE_WIDTH, (row + 1) * TILE_HEIGHT);
				}
			}
		}
		return null;
	}
	public ArrayList<DisplayableSprite> getSpider(ArrayList<Node> nodes, Universe universe) {
		ArrayList<DisplayableSprite> spider = new ArrayList<DisplayableSprite>();
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 13) {
					spider.add(new Spider(col * TILE_WIDTH - 26, row * TILE_HEIGHT+26, nodes, universe));
//					return spider;		//TODO..TEMP
				}
			}
		}
		return spider;
	}

	public CaveEntrance getCave() {
		// TODO Auto-generated method stub
		return this.cave;
	}
	public EnemySprite getEnemy() {
		// TODO Auto-generated method stub
		return this.enemy;
	}

	@Override
	public int getCenterX() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getCenterY() {
		// TODO Auto-generated method stub
		return 0;
	}
}
