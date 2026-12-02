import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT);
        game.move(); // Head should move to (1, 2)
        game.setFoodPosition(2, 2);
        game.move(); // Head should move to (2, 2), score should be 1, length should be 3
        game.changeDirection(Direction.DOWN);
        game.move(); // Head should move to (2, 3)
        game.changeDirection(Direction.LEFT);
        game.move(); // Head should move to (1, 3)
        game.changeDirection(Direction.UP);
        game.move(); // Head should move to (1, 2)
        game.changeDirection(Direction.LEFT);
        game.move(); // Game Over, as head collides with its body
    }

    public static class SnakeGame {
        private int width;
        private int height;
        private Deque<Point> body;
        private Direction direction;
        private Point food;
        private int score;
        private boolean gameOver;

        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            initialize();
        }

        public void reset() {
            initialize();
        }

        private void initialize() {
            body = new ArrayDeque<>();
            int centerX = width / 2;
            int centerY = height / 2;
            body.add(new Point(centerX, centerY));
            body.add(new Point(centerX - 1, centerY));
            direction = Direction.RIGHT;
            food = null;
            score = 0;
            gameOver = false;
        }

        public Point getHeadPosition() {
            return body.peek();
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = new Point(head.x, head.y);

            switch (direction) {
                case UP:
                    nextHead.y--;
                    break;
                case DOWN:
                    nextHead.y++;
                    break;
                case LEFT:
                    nextHead.x--;
                    break;
                case RIGHT:
                    nextHead.x++;
                    break;
            }

            if (outOfBounds(nextHead) || body.contains(nextHead)) {
                gameOver = true;
                return;
            }

            body.push(nextHead);

            if (nextHead.equals(food)) {
                food = null;
                score++;
            } else {
                body.pollLast();
            }
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public static enum Direction {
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
        public boolean equals(Object obj) {
            if (obj instanceof Point) {
                Point other = (Point) obj;
                return this.x == other.x && this.y == other.y;
            }
            return false;
        }

        @Override
        public int hashCode() {
            int result = 17;
            result = 31 * result + x;
            result = 31 * result + y;
            return result;
        }
    }
}