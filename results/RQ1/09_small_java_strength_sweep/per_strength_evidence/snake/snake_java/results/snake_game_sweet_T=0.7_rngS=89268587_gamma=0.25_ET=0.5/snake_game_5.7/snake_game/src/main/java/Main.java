
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);
        // Perform a few deterministic moves
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move(); // Advance head from (2,2) to (3,2)
        game.setFoodPosition(4, 2); // Place food at (4,2)
        game.move(); // Advance head from (3,2) to (4,2), consume food at (4,2)
        // Main exits naturally without any external IO or side effects
    }

    public static class SnakeGame {
        private static final int DEFAULT_LENGTH = 2;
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

        private void init() {
            int midX = width / 2;
            int midY = height / 2;
            body = new ArrayDeque<>();
            body.add(new Point(midX, midY));
            body.add(new Point(midX - 1, midY));
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            food = null;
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
            if (isOpposite(currentDirection, direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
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
                default:
                    return false;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = body.peekFirst();
            Point newHead = nextHeadPosition(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null; // Consume food
            } else {
                body.removeLast(); // No food was found
            }
        }

        private Point nextHeadPosition(Point head) {
            switch (direction) {
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case RIGHT:
                    return new Point(head.x + 1, head.y);
                default:
                    return head;
            }
        }

        private boolean isCollision(Point head) {
            return isOutOfBounds(head) || isSelfCollision(head);
        }

        private boolean isOutOfBounds(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point segment : body) {
                if (segment.equals(head)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            pointCheck(x, y);
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position conflicts with snake body");
                }
            }
            food = new Point(x, y);
        }

        private void pointCheck(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid Food Coordinate: out of Bounds");
            }
        }

        public int getSnakeLength() {
            return body.size();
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
            if (!(obj instanceof Point)) return false;
            Point p = (Point) obj;
            return this.x == p.x && this.y == p.y;
        }

        @Override
        public int hashCode() {
            int result = 17;
            result = 31 * result + x;
            result = 31 * result + y;
            return result;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}