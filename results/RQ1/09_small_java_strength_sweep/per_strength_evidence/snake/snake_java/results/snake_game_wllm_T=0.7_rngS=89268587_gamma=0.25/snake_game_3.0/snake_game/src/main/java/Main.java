
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame snakeGame = new SnakeGame(5, 5);
        // Perform a few deterministic moves
        snakeGame.changeDirection(Direction.RIGHT); // No-op, already right
        snakeGame.move();
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Consumes food at (3,2)
        // No external IO or side effects, return normally
    }

    public static class SnakeGame {
        private static final int INITIAL_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;
        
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
            this.reset();
        }

        public void reset() {
            this.direction = DEFAULT_DIRECTION;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
            this.body.clear();
            int cx = width / 2;
            int cy = height / 2;
            for (int i = 0; i < INITIAL_LENGTH; i++) {
                this.body.addFirst(new Point(cx - i, cy));
            }
        }

        public Point getHeadPosition() {
            return this.body.peekFirst();
        }

        public int getScore() {
            return this.score;
        }

        public boolean isGameOver() {
            return this.gameOver;
        }

        public void changeDirection(Direction direction) {
            if (isOppositeDirection(this.direction, direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (this.gameOver) {
                return;
            }

            Point head = this.getHeadPosition();
            Point newHead = this.calculateNewHeadPosition(head, this.direction);

            if (isCollision(newHead)) {
                this.gameOver = true;
                return;
            }

            this.body.addFirst(newHead);

            if (isFoodAt(newHead)) {
                this.score++;
            } else {
                this.body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position: out of bounds");
            }
            for (Point segment : this.body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Invalid food position: occupied by snake body");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return this.body.size();
        }

        private boolean isOppositeDirection(Direction dir1, Direction dir2) {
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

        private Point calculateNewHeadPosition(Point head, Direction direction) {
            switch (direction) {
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case RIGHT:
                    return new Point(head.x + 1, head.y);
            }
            return head; // Should never happen
        }

        private boolean isCollision(Point newHead) {
            return isOutOfBounds(newHead) || isSelfCollision(newHead);
        }

        private boolean isOutOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point newHead) {
            for (Point segment : this.body) {
                if (segment.equals(newHead)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isFoodAt(Point point) {
            return this.food != null && this.food.equals(point);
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
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}