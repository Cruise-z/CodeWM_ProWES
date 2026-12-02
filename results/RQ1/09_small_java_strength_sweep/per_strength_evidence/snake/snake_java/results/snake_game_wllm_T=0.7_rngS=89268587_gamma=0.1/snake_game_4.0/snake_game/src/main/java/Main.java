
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
                return;
            }

            Point head = getHeadPosition();
            Point newHead = nextHeadPosition(head, direction);

            // Check for wall collision
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                gameOver = true;
                return;
            }

            // Check for self collision
            for (Point segment : body) {
                if (newHead.equals(segment)) {
                    gameOver = true;
                    return;
                }
            }

            // Add new head
            body.addFirst(newHead);

            // Food consumption
            if (newHead.equals(food)) {
                score++;
                // Increase length by keeping the tail
            } else {
                // Normal move, remove the tail
                body.removeLast();
            }

            // Consume food if on top of it
            if (newHead.equals(food)) {
                this.food = null;
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Food position conflicts with snake body");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean oppositeDirection(Direction newDirection) {
            return (direction == Direction.UP && newDirection == Direction.DOWN) ||
                   (direction == Direction.DOWN && newDirection == Direction.UP) ||
                   (direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
                   (direction == Direction.RIGHT && newDirection == Direction.LEFT);
        }

        private Point nextHeadPosition(Point head, Direction direction) {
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
                    throw new IllegalArgumentException("Unknown direction");
            }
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

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}