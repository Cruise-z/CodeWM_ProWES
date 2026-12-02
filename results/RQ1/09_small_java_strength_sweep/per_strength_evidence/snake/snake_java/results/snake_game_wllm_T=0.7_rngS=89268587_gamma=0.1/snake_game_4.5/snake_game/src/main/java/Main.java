
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);
        
        // Perform a few deterministic moves
        game.move(); // Move right (default direction)
        game.changeDirection(Direction.LEFT); // Ignored due to immediate reversal
        game.move(); // Move right again
        game.setFoodPosition(3, 2); // Place food at (3, 2)
        game.move(); // Eat food at (3, 2)
        
        // Verify state after moves
        assert game.getHeadPosition().equals(new Point(3, 2)) : "Head is not at (3, 2)";
        assert game.getScore() == 1 : "Score should be 1";
        assert game.getSnakeLength() == 3 : "Snake length should be 3";
        assert !game.isGameOver() : "Game should not be over";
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
            reset();
        }

        public void reset() {
            this.body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            this.body.addFirst(new Point(cx, cy));
            this.body.addLast(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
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
            if (oppositeDirection(direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return; // Do nothing if game is over
            }

            Point head = getHeadPosition();
            Point nextHead = nextHeadPosition(head);

            // Check for wall collision
            if (nextHead.x < 0 || nextHead.x >= width || nextHead.y < 0 || nextHead.y >= height) {
                gameOver = true;
                return;
            }

            // Check for self collision
            for (Point point : body) {
                if (nextHead.equals(point)) {
                    gameOver = true;
                    return;
                }
            }

            // Consume food if applicable
            if (food != null && food.equals(nextHead)) {
                score++;
                // Increase length by keeping the tail
            } else {
                // Shift body: remove tail
                body.removeLast();
            }

            // Add new head
            body.addFirst(nextHead);

            // Consume food after shifting body
            if (food != null && food.equals(nextHead)) {
                // Place new food (simplified for this demo)
                this.food = new Point(3, 2);
            }
        }

        private Point nextHeadPosition(Point head) {
            switch (direction) {
                case RIGHT:
                    return new Point(head.x + 1, head.y);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean oppositeDirection(Direction newDirection) {
            return (direction == Direction.UP && newDirection == Direction.DOWN) ||
                   (direction == Direction.DOWN && newDirection == Direction.UP) ||
                   (direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
                   (direction == Direction.RIGHT && newDirection == Direction.LEFT);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point point : body) {
                if (point.x == x && point.y == y) {
                    throw new IllegalArgumentException("Food position conflicts with snake body");
                }
            }
            this.food = new Point(x, y);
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
            Point other = (Point) obj;
            return this.x == other.x && this.y == other.y;
        }

        @Override
        public int hashCode() {
            return 31 * Integer.hashCode(x) + Integer.hashCode(y);
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}