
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
                // Advance head: push new head and remove old tail
                body.addFirst(newHead);
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            Point candidateFood = new Point(x, y);
            if (!isWithinBounds(candidateFood) || body.contains(candidateFood)) {
                throw new IllegalArgumentException("Invalid food position: out of bounds or snake occupies (" + x + ',' + y + ')');
            }
            food = candidateFood;
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void init() {
            score = 0;
            gameOver = false;
            direction = DEFAULT_DIRECTION;
            body = new ArrayDeque<>();
            int midX = width / 2;
            int midY = height / 2;
            for (int i = 0; i < DEFAULT_LENGTH; i++) {
                body.add(new Point(midX - i, midY));
            }
            food = null;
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
                    throw new IllegalStateException("Unknown direction: " + direction);
            }
        }

        private boolean isWithinBounds(Point point) {
            return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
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
                    throw new IllegalStateException("Unknown direction: " + dir1);
            }
        }

        private boolean isCollision(Point head) {
            return !isWithinBounds(head) || body.contains(head);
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
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = (x != 0 ? Integer.hashCode(x) : 0);
            result = 31 * result + (y != 0 ? Integer.hashCode(y) : 0);
            return result;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}