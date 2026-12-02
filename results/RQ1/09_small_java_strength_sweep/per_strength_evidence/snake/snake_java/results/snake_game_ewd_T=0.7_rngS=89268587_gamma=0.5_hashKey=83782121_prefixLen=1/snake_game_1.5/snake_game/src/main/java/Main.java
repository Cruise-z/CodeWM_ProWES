import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);

        // Perform a few deterministic moves
        game.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        game.move();
        game.setFoodPosition(3, 2);
        game.move(); // Should consume food, increase score, and grow length

        // Reset the game
        game.reset();
    }

    public static class SnakeGame {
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
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            initializeSnakeBody();
        }

        public void reset() {
            body.clear();
            initializeSnakeBody();
            food = null;
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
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
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = calculateNextHead(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null; // Clear food after consumption
            } else {
                body.removeLast(); // Remove tail if not eating food
            }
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

        private void initializeSnakeBody() {
            int centerX = width / 2;
            int centerY = height / 2;
            body.addFirst(new Point(centerX, centerY));
            body.addFirst(new Point(centerX - 1, centerY));
        }

        private Point calculateNextHead(Point head) {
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
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isCollision(Point newHead) {
            // Wall collision
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                return true;
            }

            // Self collision
            for (Point segment : body) {
                if (segment.equals(newHead)) {
                    return true;
                }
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
            if (!(obj instanceof Point)) return false;
            Point other = (Point) obj;
            return this.x == other.x && this.y == other.y;
        }

        @Override
        public int hashCode() {
            return 31 * x + y;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}