public class Cell {
    private int row;
    private int col;
    private boolean hasShip;
    private boolean hit;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.hasShip = false;
        this.hit = false;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean hasShip() {
        return hasShip;
    }

    public boolean isHit() {
        return hit;
    }

    public void setShipPresence(boolean value) {
        hasShip = value;
    }

    public void setHit() {
        hit = true;
    }
}
