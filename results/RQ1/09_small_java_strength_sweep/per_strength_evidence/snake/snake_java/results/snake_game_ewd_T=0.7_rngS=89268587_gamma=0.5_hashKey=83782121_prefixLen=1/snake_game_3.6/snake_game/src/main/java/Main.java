import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class SnakeGame {
        private final int width;
        private final int height;
        private final Deque<Point> body;
        private Direction direction;
        private Point food;
        private int score;
        private boolean gameOver;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;
        private static final int DEFAULT_INITIAL_LENGTH = 2;

        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            this.body = new ArrayDeque<>();
            initializeSnake();
            this.direction = DEFAULT_DIRECTION;
            this.score = 0;
            this.gameOver = false;
            // No food placed initially
        }

        public void reset() {
            body.clear();
            initializeSnake();
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            food = null; // Clear food (no food until setFoodPosition is called)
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
            if (isOpposite(direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return; // Do nothing if game is over
            }

            Point head = getHeadPosition();
            Point newHead = getNextHeadPosition();

            if (isCollision(newHead)) {
                gameOver = true;
                return; // Game over due to collision
            }

            body.addFirst(newHead);
            if (newHead.equals(food)) {
                // Consume food, increase score, and grow the snake
                score++;
                // Do not remove the tail to grow the snake
                food = null; // Clear food after consumption
            } else {
                // Normal move, remove the tail
                body.pollLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            Point newFood = new Point(x, y);
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(newFood)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = newFood; // Place food at the given coordinate
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void initializeSnake() {
            // Initialize snake at the center of the grid
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // Head at (cx, cy)
            body.addLast(new Point(cx - 1, cy)); // Tail at (cx-1, cy)
        }

        private Point getNextHeadPosition() {
            Point head = getHeadPosition();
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
                    throw new IllegalStateException("Unexpected direction: " + direction);
            }
        }

        private boolean isCollision(Point point) {
            // Wall collision
            if (point.x < 0 || point.x >= width || point.y < 0 || point.y >= height) {
                return true;
            }
            // Self collision
            return body.stream().anyMatch(bodyPart -> bodyPart.equals(point));
        }

        private boolean isOpposite(Direction direction) {
            return (this.direction == Direction.UP && direction == Direction.DOWN ||
                    this.direction == Direction.DOWN && direction == Direction.UP ||
                    this.direction == Direction.LEFT && direction == Direction.RIGHT ||
                    this.direction == Direction.RIGHT && direction == Direction.LEFT);
        }
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);

        // Example moves to demonstrate the snake's behavior
        game.changeDirection(Direction.UP); // No-op since default direction is RIGHT
        game.move();
        game.changeDirection(Direction.UP); // Valid direction change
        game.move();
        game.setFoodPosition(3, 2);
        game.move();
        game.move();
        game.move();
    }
}