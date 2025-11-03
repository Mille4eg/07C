import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Ship {
    private int size;
    private List<Point> coordinates;
    private boolean sunk;

    public Ship(int size) {
        this.size = size;
        this.coordinates = new ArrayList<>();
        this.sunk = false;
    }

    public int getSize() {
        return size;
    }

    public void addCoordinate(int row, int col) {
        coordinates.add(new Point(row, col));
    }

    public boolean isHit(int row, int col) {
        for (Point p : coordinates) {
            if (p.x == row && p.y == col) {
                coordinates.remove(p);
                if (coordinates.isEmpty())
                    sunk = true;
                return true;
            }
        }
        return false;
    }

    public boolean isSunk() {
        return sunk;
    }
}
