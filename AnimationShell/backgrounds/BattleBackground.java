import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class BattleBackground implements Background {

	protected static int TILE_HEIGHT = 50;
	protected static  int TILE_WIDTH = 50;
	private Image mainBackground;
	private int backgroundWidth;
	private int backgroundHeight;
	private int centerX;
	private int centerY;
	
	private int maxCols = 0;
	private int maxRows = 0;
//	private int map[][] = new int[][] { 
//		{0, 0, 0},
//		{11, 1, 0},
//		{0, 0, 0},
//	};

//	int[][] level2 = CSVReader.importFromCSV("res/Floor1/Floor1.csv");{
//	if (level2 != null) {
//		/* Have a look at the referenced CSV file. By itself it is difficult to read, but
//		 * there is also an Excel file (i.e. a spreadsheet) in the same subfolder. A spreadsheet
//		 * is a natural way to design a complex map. From Excel (or Sheets) you can export
//		 * (or save-as) a spreadsheet as a CSV file. Note the colour coding and the modified
//		 * column widths to make the map easy to read and edit. 
//		 */
//		map = level2;
//	}
//	else {
//
//
//		map = new int[][] { 
//			{1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
//			{1,1,1,1,1,1,1,2,1,1,0,2,1,1,1,1,1,1,1,1,1},
//			{1,1,1,1,1,1,1,1,2,1,0,1,1,1,1,2,1,2,1,1,1},
//			{1,1,1,1,6,3,3,3,3,3,8,1,1,2,1,1,1,1,1,1,1},
//			{1,1,1,1,0,1,1,1,1,1,0,1,1,1,1,1,1,1,1,1,1},
//			{1,1,1,1,1,1,3,3,3,3,10,3,3,3,3,7,1,1,1,1,1},
//			{1,1,1,1,1,1,1,1,1,1,0,1,1,1,1,0,1,1,1,1,1},
//			{1,1,1,1,1,1,1,1,1,1,0,1,1,1,1,1,1,1,1,1,1},
//			{1,1,1,1,1,1,1,1,1,1,0,1,1,1,1,1,1,1,1,1,1},
//		};
//	}
//	}
	public BattleBackground() {
		try {
			this.mainBackground = ImageIO.read(new File("res/BattleBackgroundForest.png"));
		}
		catch (IOException e) {
			//System.out.println(e.toString());
		}
		backgroundWidth = mainBackground.getWidth(null);
		backgroundHeight = mainBackground.getHeight(null);
		
		centerX = backgroundWidth/2;
		centerY = backgroundHeight / 2;
//		maxRows = map.length - 1;
//		maxCols = map[0].length - 1;
	}
	public int getCenterX() {
		return centerX;
	}
	public int getCenterY() {
		return centerY;
	}
	@Override
	public Tile getTile(int col, int row) {
//		Image image = null;
//
//		if (row < 0 || row > maxRows || col < 0 || col > maxCols) {
//			image = null;
//		}
//		else if (map[row][col] == 0) {
//			image = null;
//		}
//		else if (map[row][col] == 1) {
//			image = mainBackground;
//		}
//		else {
//			image = null;
//		}

		int x = (col * backgroundWidth);
		int y = (row * backgroundHeight);

		Tile newTile = new Tile(mainBackground, x, y, backgroundWidth, backgroundHeight, false);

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

	}
//	
//	public ArrayList<DisplayableSprite> getSpawn() {
//		ArrayList<DisplayableSprite> spawns = new ArrayList<DisplayableSprite>();
//		for (int col = 0; col < map[0].length; col++) {
//			for (int row = 0; row < map.length; row++) {
//				if (map[row][col] == 11) {
//					spawns.add(new SpawnSprite(col * TILE_WIDTH, row * TILE_HEIGHT, (col + 1) * TILE_WIDTH, (row + 1) * TILE_HEIGHT));
//				}
//			}
//		}
//		return spawns;
//	}
}
