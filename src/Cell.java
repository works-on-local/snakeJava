import java.awt.Graphics;
import java.awt.Color;

class Cell {
    private int row;
    private int col;
    private CellType type;
    Cell(int row, int col, CellType type) {
        this.row = row;
        this.col = col;
        this.type = type;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public CellType getType() {
        return type;
    }
    public void draw(Graphics g, int cellsize) {
        switch(type) {
            case SNAKE_HEAD:
                g.setColor(Color.GREEN);
                break;
            case SNAKE_BODY:
                g.setColor(Color.GREEN.darker());
                break;
            case FOOD:
                g.setColor(Color.RED);
                break;
            case EMPTY:
                g.setColor(Color.BLACK);
                break;
        }
        g.fillRect(col * cellsize, row* cellsize, cellsize, cellsize);
        
    }
}   