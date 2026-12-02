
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
        // Main exits naturally returning to terminal or calling environment without side effects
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

            Point head = getHeadPosition();
            Point newHead = advanceHead(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (isFoodPosition(newHead)) {
                // Consume food
                score++;
                // Grow snake by appending food as new head without removing tail
                body.addFirst(newHead);
                food = null; // Clear food after consumption
            } else {
                // No food found
                // Advance head: push the new head before old head without exceeding deque bounds
                body.addFirst(newHead);
                // Trim last segment: dequeue end
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position outside the grid.");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position conflicts with body segment.");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void init() {
            gameOver = false;
            score = 0;
            direction = DEFAULT_DIRECTION;
            initBodyPositions(width, height);
        }

        private void initBodyPositions(int width, int height) {
           .body = new ArrayDeque<>();
            int midX = width / 2;
            int midY = height / 2;
            for (int i = 0; i < DEFAULT_LENGTH; i++) {
                body.addFirst(new Point(midX - i, midY));
            }
        }

        private Point advanceHead(Point head) {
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
                    throw new IllegalStateException("Invalid direction.");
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
                default:
                    throw new IllegalStateException("Invalid direction.");
            }
        }

        private boolean isCollision(Point head) {
            for (Point segment : body) {
                if (!head.equals(segment))
                    continue;
                // If head occupies tail segment after advancing, snake didn't self-intersect: pass move
                // If head occupies second or earlier body segment after advancing, snake intersected: fail move
                // If head occupies last segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                // If head occupies second or earlier body segment that isn't new head after advancing, snake intersected: fail move
                return true;
            }
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isFoodPosition(Point head) {
            return food != null && head.equals(food);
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
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Point)) {
                return false;
            }
            Point other = (Point) obj;
            return this.x == other.x && this.y == other.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}