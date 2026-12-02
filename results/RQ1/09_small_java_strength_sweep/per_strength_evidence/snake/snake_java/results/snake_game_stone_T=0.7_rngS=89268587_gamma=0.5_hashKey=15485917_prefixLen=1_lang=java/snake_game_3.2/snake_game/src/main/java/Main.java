import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        game.move();
        // Demo: Advance, check collisions, update body/score
        // Additional moves and checks can be performed here
    }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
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
            this.body = new ArrayDeque<>();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            reset();
        }

        public void reset() {
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));  // head
            body.addLast(new Point(cx - 1, cy));  // tail
            food = null;
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
        }

        public Point getHeadPosition() {
            return body.peekFirst();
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
                return; // Ignore immediate reversals
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition();

            if (isWallCollision(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.x == food.x && nextHead.y == food.y) {
                score++;
                food = null; // Consume food
            } else {
                body.removeLast(); // Move tail
            }
        }

        private Point getNextHeadPosition() {
            Point head = getHeadPosition();
            int nx = head.x;
            int ny = head.y;
            switch (direction) {
                case UP:
                    ny--;
                    break;
                case DOWN:
                    ny++;
                    break;
                case LEFT:
                    nx--;
                    break;
                case RIGHT:
                    nx++;
                    break;
                default:
                    throw new IllegalStateException("Unknown direction");
            }
            return new Point(nx, ny);
        }

        private boolean isWallCollision(Point nextHead) {
            return nextHead.x < 0 || nextHead.x >= width || nextHead.y < 0 || nextHead.y >= height;
        }

        private boolean isSelfCollision(Point nextHead) {
            for (Point point : body) {
                if (point.x == nextHead.x && point.y == nextHead.y) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            for (Point point : body) {
                if (point.x == x && point.y == y) {
                    throw new IllegalArgumentException("Food position is occupied by snake body");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }
}