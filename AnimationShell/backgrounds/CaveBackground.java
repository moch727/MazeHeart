import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class CaveBackground implements Background {

	protected static int TILE_HEIGHT = 50;
	protected static  int TILE_WIDTH = 50;
	private Image stone;
	private Image pit;
	private Image mossStone;
	
	private int maxCols = 0;
	private int maxRows = 0;
	private int map[][] = null;

	CaveEntrance cave = null;
	EnemySprite bats = null;
	EyeSprite eye = null;
	EnemySprite slime = null;
	public CaveBackground() {
		try {
			this.pit = ImageIO.read(new File("res/Cave/Void.png"));
			this.stone = ImageIO.read(new File("res/Cave/stone.png"));
			this.mossStone = ImageIO.read(new File("res/Cave/mossStone.png"));
			
			map = CSVReader.importFromCSV("res/Cave/Floor1.csv");			
		}
		catch (IOException e) {
			//System.out.println(e.toString());
		}
		maxRows = map.length - 1;
		maxCols = map[0].length - 1;
		
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 5) {					
					eye = new EyeSprite(col * TILE_WIDTH, row * TILE_HEIGHT, (col + 1) * TILE_WIDTH, (row + 1) * TILE_HEIGHT);
				}
			}
		}
	}
	
	public Tile getTile(int col, int row) {
		Image image = null;

		if (row < 0 || row > maxRows || col < 0 || col > maxCols) {
			image = null;
		}
		else if (map[row][col] == 0 || map[row][col] == 4 || map[row][col] == 5) {
			image = stone;
		}
		else if (map[row][col] == 2 || map[row][col] == 6 || map[row][col] == 10) {
			image = mossStone;
		}
		else if (map[row][col] == 1 || map[row][col] == 3 || map[row][col] == 7 || map[row][col] == 8) {
			image = pit;
		}
		else if (map[row][col] == 9) {
			image = stone;
		}
		else {
			image = null;
		}

		int x = (col * TILE_WIDTH);
		int y = (row * TILE_HEIGHT);

		Tile newTile = new Tile(image, x, y, TILE_WIDTH, TILE_HEIGHT, false);

		return newTile;
	}
	@Override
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
	@Override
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
	@Override
	public double getShiftX() {
		return 0;
	}
	@Override
	public double getShiftY() {
		return 0;
	}
	@Override
	public void setShiftX(double shiftX) {

	}
	@Override
	public void setShiftY(double shiftY) {

	}

	@Override
	public void update(Universe universe, long actual_delta_time) {
		// TODO Auto-generated method stub

	}
	public ArrayList<DisplayableSprite> getBarriers() {
		ArrayList<DisplayableSprite> barriers = new ArrayList<DisplayableSprite>();
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 1 || map[row][col] == 8) {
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
				if (map[row][col] == 4) {
					spawns.add(new SpawnSprite(col * TILE_WIDTH, row * TILE_HEIGHT, (col + 1) * TILE_WIDTH, (row + 1) * TILE_HEIGHT));
				}
			}
		}
		return spawns;
	}
	public ArrayList<DisplayableSprite> getHint() {
		ArrayList<DisplayableSprite> hints = new ArrayList<DisplayableSprite>();
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 8) {
					hints.add(new hintSprite(col * TILE_WIDTH, row * TILE_HEIGHT, (col + 1) * TILE_WIDTH, (row + 1) * TILE_HEIGHT));
				}
			}
		}
		return hints;
	}

	public ArrayList<DisplayableSprite> getBat(ArrayList<Node> nodes, Universe CaveUniverse1) {
		ArrayList<DisplayableSprite> enemies = new ArrayList<DisplayableSprite>();
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 9) {
					enemies.add(new Bat(col * TILE_WIDTH + 26, row * TILE_HEIGHT+26, nodes, CaveUniverse1));
				}
			}
		}
		return enemies;
	}
	public ArrayList<DisplayableSprite> getElecSlime(ArrayList<Node> nodes, Universe CaveUniverse1) {
		ArrayList<DisplayableSprite> slimes = new ArrayList<DisplayableSprite>();
		for (int col = 0; col < map[0].length; col++) {
			for (int row = 0; row < map.length; row++) {
				if (map[row][col] == 10) {
					slimes.add(new ElectricSlime(col * TILE_WIDTH + 26, row * TILE_HEIGHT+26, nodes, CaveUniverse1));
				}
			}
		}
		return slimes;
	}

	
	public EyeSprite getEye() {
		return this.eye;
	}
	public EnemySprite getBats() {
		return this.bats;
	}
	public EnemySprite getSlimes() {
		return this.slime;
	}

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
