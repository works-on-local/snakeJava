import javax.swing.JFrame;
import javax.swing.Timer;

class Game {
    private JFrame window;
    private Board board;
    private Snake snake;
    private GamePanel gamePanel;
    private Timer timer;
    private boolean gameOver = false;

    public Game() {
        window = new JFrame("Snake");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        board = new Board(25, 25);
        Cell initialPosition = new Cell(12, 12, CellType.SNAKE_HEAD);
        snake = new Snake(initialPosition, Direction.RIGHT);
        gamePanel = new GamePanel(snake, board, this);
        board.spawnFood(snake);
        
        timer = new Timer(100, e -> {
            Cell nextHead = snake.getNextHead();
            if (board.getCell(nextHead.getRow(), nextHead.getCol()) == null || snake.collidesWithBody(nextHead)) {
                gameOver = true;
                timer.stop();
                gamePanel.gameOver();
            }
            else {
                
                Cell targetCell = board.getCell(nextHead.getRow(), nextHead.getCol());
                if (targetCell.getType() == CellType.FOOD)  {
                    board.removeFood(nextHead.getRow(), nextHead.getCol());
                    board.spawnFood(snake);

                    snake.move(true);
                } else {
                    snake.move(false);
                }
                gamePanel.repaint();
            }
            
        });
        
        
        window.add(gamePanel);
        window.setSize(516, 539);
        window.setVisible(true);
        timer.start();
    }
    public void restart() {
        Cell initialPosition = new Cell(12, 12, CellType.SNAKE_HEAD);
        snake = new Snake(initialPosition, Direction.RIGHT);
        gamePanel.setSnake(snake);
        gamePanel.reset();
        gameOver = false;
        board.clearFood();
        board.spawnFood(snake);
        timer.start();
    }
}