
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);
        
        // Perform a few deterministic moves
        game.move(); // Move right (default direction)
        game.changeDirection(Direction.UP);
        game.move();
        game.changeDirection(Direction.RIGHT);
        game.setFoodPosition(3, 2);
        game.move(); // Eat food at (3, 2)

        // Verify game state
        assert game.getHeadPosition().equals(new Point(3, 2));
        assert game.getScore() == 1;
        assert game.getSnakeLength() == 3;
        assert !game.isGameOver();

        // Reset game and verify initial state
        game.reset();
        assert game.getHeadPosition().equals(new Point(2, 2));
        assert game.getScore() == 0;
        assert game.getSnakeLength() == 2;
        assert !game.isGameOver();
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
            initializeSnake();
        }

        public void reset() {
            this.body.clear();
            this.direction = Direction.RIGHT;
            this.food = null;
            this.score = 0;
            this.gameOver = false;
            initializeSnake();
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
            if (oppositeDirection(this.direction, direction)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = nextHeadPosition(head);

            // Check for wall collision
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                gameOver = true;
                return;
            }

            // Check for self collision
            if (body.contains(newHead)) {
                gameOver = true;
                return;
            }

            // Check for food consumption
            if (food != null && newHead.equals(food)) {
                score++;
                food = null;
            } else {
                // Shift body: remove tail
                body.pollLast();
            }

            // Add new head
            body.offerFirst(newHead);

            // Food consumption leads to growth
            if (food == null) {
                // Place food at a random position not occupied by the snake
                // For simplicity and determinism, this is left as a TODO
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            Point foodPosition = new Point(x, y);
            if (body.contains(foodPosition)) {
                throw new IllegalArgumentException("Food position occupied by snake");
            }
            this.food = foodPosition;
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void initializeSnake() {
            int cx = width / 2;
            int cy = height / 2;
            body.offerLast(new Point(cx - 1, cy));
            body.offerFirst(new Point(cx, cy));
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
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean oppositeDirection(Direction current, Direction next) {
            return (current == Direction.UP && next == Direction.DOWN) ||
                   (current == Direction.DOWN && next == Direction.UP) ||
                   (current == Direction.LEFT && next == Direction.RIGHT) ||
                   (current == Direction.RIGHT && next == Direction.LEFT);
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
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}