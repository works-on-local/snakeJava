import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;

public class GamePanel extends JPanel {
    private Snake snake;
    private InputHandler inputHandler;
    private Board board;
    private JButton restartButton;
    private boolean isGameOver = false;
    private Game game;

    public GamePanel(Snake snake, Board board, Game game) {
        this.snake = snake;
        this.board = board;
        this.game = game;
        inputHandler = new InputHandler(snake, this);
        restartButton = new JButton("RESTART");
        add(restartButton);
        restartButton.setVisible(false);
        restartButton.addActionListener(e -> game.restart());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        board.draw(g, 20);
        snake.draw(g); 
        if (isGameOver) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("GAME OVER", 110, 250);
} 
    }

    public void gameOver() {
        isGameOver = true;
        restartButton.setVisible(true);
        repaint();
    }
    public void setSnake(Snake snake) {
        this.snake = snake;
        this.inputHandler = new InputHandler(snake, this);

}
    public void reset() {
        isGameOver = false;
        restartButton.setVisible(false);
        repaint();
    }
}