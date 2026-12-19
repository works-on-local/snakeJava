import java.util.ArrayList;
import java.awt.Graphics;
class Snake {

private int headRow;
private int headCol;
private Cell head;
private Cell newHead;
private ArrayList<Cell> body;
private Direction direction;

Snake(Cell initialPosition, Direction initialDirection) {
    body = new ArrayList<>();
    body.add(initialPosition);
    direction = initialDirection;
    if (initialDirection == Direction.UP) {
        body.add(new Cell(initialPosition.getRow() + 1, initialPosition.getCol(), CellType.SNAKE_BODY));
    }
    if (initialDirection == Direction.DOWN) {
        body.add(new Cell(initialPosition.getRow() - 1, initialPosition.getCol(), CellType.SNAKE_BODY));
    }
    if (initialDirection == Direction.LEFT) {
        body.add(new Cell(initialPosition.getRow(), initialPosition.getCol() + 1, CellType.SNAKE_BODY));
    }
    if (initialDirection == Direction.RIGHT) {
        body.add(new Cell(initialPosition.getRow(), initialPosition.getCol() - 1, CellType.SNAKE_BODY));
    }
}

public ArrayList<Cell> getBody() {
    return body;

    }

public Direction getDirection() {
    return direction;
}

public void move(boolean grow) {
    head = body.get(0);
    headRow = head.getRow();
    headCol = head.getCol();
    if (direction == Direction.UP) {
        newHead = new Cell(headRow - 1, headCol, CellType.SNAKE_HEAD);
    } else if (direction == Direction.DOWN) {
        newHead = new Cell(headRow + 1, headCol, CellType.SNAKE_HEAD);
    } else if (direction == Direction.LEFT) {
        newHead = new Cell(headRow, headCol - 1, CellType.SNAKE_HEAD);
    } else if (direction == Direction.RIGHT) {
        newHead = new Cell(headRow, headCol + 1, CellType.SNAKE_HEAD);
    }

    body.add(0, newHead);
    if (!grow) {
        body.remove(body.size() - 1);
} 
}

public void setDirection(Direction newDirection) {
    if (direction == Direction.UP && newDirection != Direction.DOWN) {
        direction = newDirection;
    } else if (direction == Direction.DOWN && newDirection != Direction.UP) {
        direction = newDirection;
    } else if (direction == Direction.LEFT && newDirection != Direction.RIGHT) {
        direction = newDirection;
    } else if (direction == Direction.RIGHT && newDirection != Direction.LEFT) {
        direction = newDirection;
    }
}
public void draw(Graphics g) {
    for (Cell cell : body) {
        cell.draw(g, 20);
    }
}

public Cell getNextHead() {
    Cell nextHead = null;
    head = body.get(0);
    headRow = head.getRow();
    headCol = head.getCol();
    if (direction == Direction.UP) {
        nextHead = new Cell(headRow - 1, headCol, CellType.SNAKE_HEAD);
    } else if (direction == Direction.DOWN) {
        nextHead = new Cell(headRow + 1, headCol, CellType.SNAKE_HEAD);
    } else if (direction == Direction.LEFT) {
        nextHead = new Cell(headRow, headCol - 1, CellType.SNAKE_HEAD);
    } else if (direction == Direction.RIGHT) {
        nextHead = new Cell(headRow, headCol + 1, CellType.SNAKE_HEAD);
    }
    return nextHead;
}
public boolean collidesWithBody(Cell nextHead) {
    for (int i = 1; i < body.size(); i++) {
        Cell bodyPart = body.get(i);
        if (nextHead.getRow() == bodyPart.getRow() && nextHead.getCol() == bodyPart.getCol()) {
            return true;
        }
    }
    return false;

}
}