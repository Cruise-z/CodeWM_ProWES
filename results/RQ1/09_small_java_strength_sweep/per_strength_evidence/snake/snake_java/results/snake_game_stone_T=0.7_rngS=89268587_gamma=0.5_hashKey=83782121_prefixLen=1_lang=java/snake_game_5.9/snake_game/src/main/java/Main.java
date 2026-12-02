import java.util.Deque;
import java.util.LinkedList;

public class Main {

  public static void main(String[] args) {
    Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
    snakeGame.setFoodPosition(3, 2);
    snakeGame.move();
    System.out.println("Head Position: " + snakeGame.getHeadPosition()); // Should print (3, 2)
    System.out.println("Score: " + snakeGame.getScore()); // Should print 1
    System.out.println("Snake Length: " + snakeGame.getSnakeLength()); // Should print 3
    System.out.println("Is Game Over: " + snakeGame.isGameOver()); // Should print false
  }

  public static class SnakeGame {
    private final int width;
    private final int height;
    private final Deque<Main.Point> body;
    private Main.Direction direction;
    private Main.Point food;
    private int score;
    private boolean gameOver;

    public SnakeGame(int width, int height) {
      this.width = width;
      this.height = height;
      this.body = new LinkedList<>();
      this.direction = Main.Direction.RIGHT;
      this.score = 0;
      this.gameOver = false;
      initBody();
    }

    private void initBody() {
      int startX = width / 2;
      int startY = height / 2;
      this.body.offerLast(new Main.Point(startX, startY));
      this.body.offerLast(new Main.Point(startX - 1, startY));
    }

    public void reset() {
      this.body.clear();
      initBody();
      this.direction = Main.Direction.RIGHT;
      this.score = 0;
      this.gameOver = false;
      this.food = null;
    }

    public Main.Point getHeadPosition() {
      return this.body.peekLast();
    }

    public int getScore() {
      return this.score;
    }

    public boolean isGameOver() {
      return this.gameOver;
    }

    public void changeDirection(Main.Direction direction) {
      if (isOppositeDirection(this.direction, direction)) {
        return;
      }
      this.direction = direction;
    }

    private boolean isOppositeDirection(Main.Direction current, Main.Direction next) {
      switch (current) {
        case UP:
          return next == Main.Direction.DOWN;
        case DOWN:
          return next == Main.Direction.UP;
        case LEFT:
          return next == Main.Direction.RIGHT;
        case RIGHT:
        default:
          return next == Main.Direction.LEFT;
      }
    }

    public void move() {
      if (this.gameOver) {
        return;
      }

      Main.Point newHead = getNewHead();
      if (isCollision(newHead)) {
        this.gameOver = true;
        return;
      }

      if (newHead.equals(this.food)) {
        consumeFood(newHead);
      } else {
        normalMove(newHead);
      }
    }

    private boolean isCollision(Main.Point newHead) {
      return isOutOfBounds(newHead) || isSelfCollision(newHead);
    }

    private boolean isOutOfBounds(Main.Point point) {
      return point.getX() < 0 || point.getX() >= this.width || point.getY() < 0 || point.getY() >= this.height;
    }

    private boolean isSelfCollision(Main.Point newHead) {
      return this.body.contains(newHead);
    }

    private Main.Point getNewHead() {
      Main.Point currentHead = getHeadPosition();
      switch (this.direction) {
        case UP:
          return new Main.Point(currentHead.getX(), currentHead.getY() - 1);
        case DOWN:
          return new Main.Point(currentHead.getX(), currentHead.getY() + 1);
        case LEFT:
          return new Main.Point(currentHead.getX() - 1, currentHead.getY());
        case RIGHT:
        default:
          return new Main.Point(currentHead.getX() + 1, currentHead.getY());
      }
    }

    private void consumeFood(Main.Point newHead) {
      this.body.offerLast(newHead);
      this.score += 1;
      this.food = null;
    }

    private void normalMove(Main.Point newHead) {
      this.body.offerLast(newHead);
      this.body.pollFirst();
    }

    public void setFoodPosition(int x, int y) {
      Main.Point newFood = new Main.Point(x, y);
      if (isOutOfBounds(newFood) || this.body.contains(newFood)) {
        throw new IllegalArgumentException("Invalid food position");
      }
      this.food = newFood;
    }

    public int getSnakeLength() {
      return this.body.size();
    }
  }

  public static class Point {
    public final int x;
    public final int y;

    public Point(int x, int y) {
      this.x = x;
      this.y = y;
    }

    public int getX() {
      return this.x;
    }

    public int getY() {
      return this.y;
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      Point that = (Point) o;
      return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
      int result = x;
      result = 31 * result + y;
      return result;
    }

    @Override
    public String toString() {
      return "(" + x + "," + y + ")";
    }
  }

  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}