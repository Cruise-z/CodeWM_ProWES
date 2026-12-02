import java.util.Deque;
import java.util.LinkedList;
import java.awt.Point;

public class Main {

    public static class SnakeGame {
        public static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

        public int width;
        public int height;
        public Deque<Point> body;
        public Direction direction;
        public Point food;
        public int score;
        public boolean gameOver;

        public SnakeGame(int width, int height) {
            initialize(width, height);
        }

        public void initialize(int width, int height) {
            this.width = width;
            this.height = height;
            body = new LinkedList<>();
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            placeInitialBody();
            food = null;
        }

        public void reset() {
            initialize(width, height);
        }

        public Point getHeadPosition() {
            return !body.isEmpty() ? body.peekLast() : null;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (this.direction == Direction.UP && direction == Direction.DOWN ||
                this.direction == Direction.DOWN && direction == Direction.UP ||
                this.direction == Direction.LEFT && direction == Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction == Direction.LEFT) {
                return;  // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = nextPosition(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addLast(newHead);
            if (newHead.equals(food)) {  // Consume food
                score++;
                food = null;  // Clear food after consumption
            } else {
                body.pollFirst();  // Shift body, removing tail
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || y < 0 || x >= width || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point nextPosition(Point current) {
            int nx = current.x;
            int ny = current.y;
            switch (direction) {
                case UP:
                    ny -= 1;
                    break;
                case DOWN:
                    ny += 1;
                    break;
                case LEFT:
                    nx -= 1;
                    break;
                case RIGHT:
                    nx += 1;
                    break;
            }
            return new Point(nx, ny);
        }

        private boolean isCollision(Point point) {
            return point.x < 0 || point.y < 0 || point.x >= width || point.y >= height || body.contains(point);
        }

        private void placeInitialBody() {
            body.clear();
            int startX = width / 2;
            int startY = height / 2;
            body.add(new Point(startX, startY));
            body.add(new Point(startX - 1, startY));
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(x) * 13 + Integer.hashCode(y);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o instanceof Point) {
                Point other = (Point) o;
                return x == other.x && y == other.y;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        snakeGame.changeDirection(Direction.RIGHT);
        snakeGame.move();
        snakeGame.move();
        snakeGame.setFoodPosition(3, 1);
        snakeGame.changeDirection(Direction.UP);
        snakeGame.move();
    }
}