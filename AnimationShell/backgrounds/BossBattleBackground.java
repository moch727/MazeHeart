import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class BossBattleBackground implements Background {

	protected static int TILE_HEIGHT = 50;
	protected static  int TILE_WIDTH = 50;
	private Image mainBackground;
	private int backgroundWidth;
	private int backgroundHeight;
	private int centerX;
	private int centerY;
	
	private int maxCols = 0;
	private int maxRows = 0;

	public BossBattleBackground() {
		try {
			this.mainBackground = ImageIO.read(new File("res/LavaBackground.png"));
		}
		catch (IOException e) {
			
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
}
