
import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame snakeGame = new SnakeGame(5, 5);
        // Perform a few deterministic moves
        snakeGame.changeDirection(Direction.RIGHT); // No-op, already right
        snakeGame.move();
        // Additional deterministic moves for demonstration
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.move(); // Eat the food at (3,2)
        // Verify game state: score should be 1, snake length should be 3
        // No IO or side effects, return normally without modification of external global state
    }

    public static class SnakeGame {
        private static final int INITIAL_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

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
            init();
        }

        public void reset() {
            init();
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
            if (isOpposite(this.direction, direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = new Point(getHeadPosition());
            switch (direction) {
                case UP:
                    head.y--;
                    break;
                case DOWN:
                    head.y++;
                    break;
                case LEFT:
                    head.x--;
                    break;
                case RIGHT:
                    head.x++;
                    break;
            }

            // Check for wall collision
            if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
                gameOver = true;
                return;
            }

            // Check for self collision
            for (Point segment : body) {
                if (segment.equals(head)) {
                    gameOver = true;
                    return;
                }
            }

            // Check for food consumption
            if (food != null && head.equals(food)) {
                score++;
                food = null; // Food consumed
            } else {
                // Remove tail
                body.pollLast();
            }

            // Add new head
            body.offerFirst(head);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position occupied by snake body");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void init() {
            score = 0;
            gameOver = false;
            direction = DEFAULT_DIRECTION;
            food = null;
            body = new LinkedList<>();
            int cx = width / 2;
            int cy = height / 2;
            for (int i = 0; i < INITIAL_LENGTH; i++) {
                body.addLast(new Point(cx - i, cy));
            }
        }

        private boolean isOpposite(Direction dir1, Direction dir2) {
            switch (dir1) {
                case UP:
                    return dir2 == Direction.DOWN;
                case DOWN:
                    return dir2 == Direction.UP;
                case LEFT:
                    return dir2 == Direction.RIGHT;
                case RIGHT:
                    return dir2 == Direction.LEFT;
            }
            return false;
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
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Point point = (Point) obj;
            return this.x == point.x && this.y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}