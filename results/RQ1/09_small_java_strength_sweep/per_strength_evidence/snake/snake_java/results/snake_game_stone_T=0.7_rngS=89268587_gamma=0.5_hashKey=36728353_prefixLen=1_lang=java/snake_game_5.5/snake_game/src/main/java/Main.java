import java.awt.Point;
import java.util.Deque;
import java.util.ArrayDeque;

public class Main {

  public static void main(String[] args) {
    SnakeGame snakeGame = new SnakeGame(5, 5);
    snakeGame.changeDirection(Direction.RIGHT);
    snakeGame.move(); // Move to (1, 0)
    snakeGame.move(); // Move to (2, 0)
    snakeGame.move(); // Move to (3, 0)
    snakeGame.move(); // Move to (4, 0)
    snakeGame.move(); // Hit the wall, gameOver should be true
  }

  public static class SnakeGame {
    private final int width;
    private final int height;
    private final Deque<Point> body;
    private Direction direction;
    private Point food;
    private int score;
    private boolean gameOver;

    public SnakeGame(int width, int height) {
      this.width = width;
      this.height = height;
      this.body = new ArrayDeque<>();
      this.direction = Direction.RIGHT;
      this.score = 0;
      this.gameOver = false;
      reset();
    }

    public void reset() {
      this.body.clear();
      int cx = width / 2;
      int cy = height / 2;
      this.body.addFirst(new Point(cx, cy));    // head
      this.body.addFirst(new Point(cx - 1, cy)); // tail
      this.score = 0;
      this.gameOver = false;
    }

    public Main.Point getHeadPosition() {
      return new Main.Point(body.getFirst().x, body.getFirst().y);
    }

    public int getScore() {
      return score;
    }

    public boolean isGameOver() {
      return gameOver;
    }

    public void changeDirection(Direction direction) {
      if (!opposites(this.direction, direction)) {
        this.direction = direction;
      }
    }

    public void move() {
      if (gameOver) {
        return;
      }

      Point head = body.getFirst();
      Point newHead = new Point(0, 0);

      switch (this.direction) {
        case RIGHT:
          newHead = new Point(head.x + 1, head.y);
          break;
        case LEFT:
          newHead = new Point(head.x - 1, head.y);
          break;
        case UP:
          newHead = new Point(head.x, head.y - 1);
          break;
        case DOWN:
          newHead = new Point(head.x, head.y + 1);
          break;
      }

      if (wallCollision(newHead) || selfCollision(newHead)) {
        gameOver = true;
        return;
      }

      body.addFirst(newHead);

      if (food != null && newHead.equals(food)) {
        consumeFood(newHead);
      } else {
        shiftBody();
      }
    }

    private boolean wallCollision(Point point) {
      return (point.x < 0 || point.x >= width || point.y < 0 || point.y >= height);
    }

    private boolean selfCollision(Point point) {
      for (int i = 0; i < body.size() - 1; i++) {
        if (point.equals(body.toArray(new Main.Point[0])[i])) {
          return true;
        }
      }
      return false;
    }

    private void shiftBody() {
      body.removeLast(); // Remove the last segment
    }

    private void consumeFood(Point newHead) {
      score++; // Increase score
      resetFood(newHead); // Food eaten, clear food position
    }

    private void resetFood(Point newHead) {
      for (int i = 0; i < width; i++) {
        for (int j = 0; j < height; j++) {
          Point potentialPosition = new Point(i, j);
          if (!body.contains(potentialPosition) && !potentialPosition.equals(newHead)) {
            food = new Point(i, j);
            return;
          }
        }
      }
      food = null; // No empty spots for food
    }

    public void setFoodPosition(int x, int y) {
      Point foodPoint = new Point(x, y);
      if (foodPoint.x < 0 || foodPoint.x >= width || foodPoint.y < 0 || foodPoint.y >= height) {
        throw new IllegalArgumentException("Food position is out of grid bounds.");
      }
      if (body.contains(foodPoint)) {
        throw new IllegalArgumentException("Food cannot overlap snake body");
      }
      this.food = foodPoint;
    }

    public int getSnakeLength() {
      return body.size();
    }

    private boolean opposites(Direction a, Direction b) {
      return (a == Direction.UP && b == Direction.DOWN) ||
          (a == Direction.DOWN && b == Direction.UP) ||
          (a == Direction.RIGHT && b == Direction.LEFT) ||
          (a == Direction.LEFT && b == Direction.RIGHT);
    }
  }

  public static class Point {
    public final int x;
    public final int y;

    public Point(int x, int y) {
      this.x = x;
      this.y = y;
    }

    @Override
    public boolean equals(Object obj) {
      if (obj instanceof Point) {
        Point p = (Point) obj;
        return p.x == x && p.y == y;
      }
      return false;
    }

    @Override
    public int hashCode() {
      return 37 * x + y;
    }
  }

  public enum Direction {
    UP, DOWN, LEFT, RIGHT;
  }
}