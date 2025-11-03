import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {
    private Cell[][] grid;
    private List<Ship> ships;
    private static final int SIZE = 10;
    private static final int[] SHIP_SIZES = { 5, 4, 3, 3, 2 };

    public GameBoard() {
        grid = new Cell[SIZE][SIZE];
        ships = new ArrayList<>();
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                grid[r][c] = new Cell(r, c);
        placeShipsRandomly();
    }

    public void placeShipsRandomly() {
        Random rand = new Random();
        for (int shipSize : SHIP_SIZES) {
            boolean placed = false;
            while (!placed) {
                int row = rand.nextInt(SIZE);
                int col = rand.nextInt(SIZE);
                boolean horizontal = rand.nextBoolean();
                if (canPlaceShip(row, col, shipSize, horizontal)) {
                    Ship ship = new Ship(shipSize);
                    for (int i = 0; i < shipSize; i++) {
                        int r = row + (horizontal ? 0 : i);
                        int c = col + (horizontal ? i : 0);
                        grid[r][c].setShipPresence(true);
                        ship.addCoordinate(r, c);
                    }
                    ships.add(ship);
                    placed = true;
                }
            }
        }
    }

    private boolean canPlaceShip(int row, int col, int size, boolean horizontal) {
        if (horizontal && col + size > SIZE)
            return false;
        if (!horizontal && row + size > SIZE)
            return false;
        for (int i = 0; i < size; i++) {
            int r = row + (horizontal ? 0 : i);
            int c = col + (horizontal ? i : 0);
            if (grid[r][c].hasShip())
                return false;
        }
        return true;
    }

    public boolean checkHit(int row, int col) {
        if (grid[row][col].isHit())
            return false;
        grid[row][col].setHit();
        for (Ship s : ships) {
            if (s.isHit(row, col))
                return true;
        }
        return false;
    }

    public boolean allShipsSunk() {
        for (Ship s : ships) {
            if (!s.isSunk())
                return false;
        }
        return true;
    }

    public Cell getCell(int r, int c) {
        return grid[r][c];
    }
}
