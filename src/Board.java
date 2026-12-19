import java.awt.Graphics;
import java.util.Random;

class Board {
    private Cell[][] grid;
    private int rows;
    private int cols;
    private Random random = new Random();   

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new Cell[rows][cols];
        for (int i=0; i < rows; i++) {
            for (int j=0; j < cols; j++) {
                grid[i][j] = new Cell(i, j, CellType.EMPTY);
            }
        }
        
    }

    public Cell getCell(int row, int col) { 
        if (row >=0 && row < rows && col >= 0 && col < cols) {
            return grid[row][col];
        }
        return null;
    }
    public void draw(Graphics g, int cellSize) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j].draw(g, cellSize);
            }
        }
    }
    private boolean isOnSnake(int row, int col, Snake snake) {
            for (Cell cell : snake.getBody()) {
                if (cell.getRow() == row && cell.getCol() == col) {
                    return true;
                }
            }
            return false;
        }
    public void spawnFood(Snake snake) {
        int row, col;
        
        do {
            row = random.nextInt(rows);
            col = random.nextInt(cols);
        } while (grid[row][col].getType() != CellType.EMPTY || isOnSnake(row, col, snake));
        grid[row][col] = new Cell(row, col, CellType.FOOD);
    }
    public void removeFood(int row, int col) {
        if (grid[row][col].getType() == CellType.FOOD) {
            grid[row][col] = new Cell(row, col, CellType.EMPTY);
        }
    }
    public void clearFood() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j].getType() == CellType.FOOD) {
                    grid[i][j] = new Cell(i, j, CellType.EMPTY);
                }
            }
        }
    }
}