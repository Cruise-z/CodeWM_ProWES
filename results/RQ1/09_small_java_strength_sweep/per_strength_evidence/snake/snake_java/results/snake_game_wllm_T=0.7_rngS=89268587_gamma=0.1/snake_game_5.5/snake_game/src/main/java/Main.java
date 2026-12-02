
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);
        
        // Perform a few deterministic moves
        game.move();       // Move right (default direction)
        game.changeDirection(Direction.DOWN);
        game.move();       // Move down
        game.setFoodPosition(3, 2);
        game.move();       // Eat food at (3, 2)
        game.changeDirection(Direction.RIGHT);
        game.move();       // Move right
        
        // Verify the expected score and game state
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
            initializeGame();
        }

        public void reset() {
            initializeGame();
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

        public void changeDirection(Direction newDirection) {
            if (oppositeDirection(direction, newDirection)) {
                return; // Ignore immediate reversal
            }
            direction = newDirection;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = new Point(
                head.x + (direction == Direction.RIGHT ? 1 : (direction == Direction.LEFT ? -1 : 0)),
                head.y + (direction == Direction.DOWN ? 1 : (direction == Direction.UP ? -1 : 0))
            );

            if (isCollision(newHead)) {
                gameOver = true;
            } else {
                body.addFirst(newHead);
                if (food != null && newHead.equals(food)) {
                    food = null;
                    score++;
                    // Increase length by growing the snake's body
                } else {
                    // Move normally by removing the tail
                    body.removeLast();
                }
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point point : body) {
                if (point.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position conflicts with snake's body");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void initializeGame() {
            int cx = width / 2;
            int cy = height / 2;
            body = new ArrayDeque<>();
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
            score = 0;
            direction = Direction.RIGHT;
            gameOver = false;
            food = null;
        }

        private boolean isCollision(Point newHead) {
            for (Point point : body) {
                if (point.equals(newHead)) {
                    // Self-collision
                    return true;
                }
            }
            // Wall-collision
            return newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height;
        }

        private boolean oppositeDirection(Direction oldDirection, Direction newDirection) {
            return (oldDirection == Direction.UP && newDirection == Direction.DOWN) ||
                   (oldDirection == Direction.DOWN && newDirection == Direction.UP) ||
                   (oldDirection == Direction.LEFT && newDirection == Direction.RIGHT) ||
                   (oldDirection == Direction.RIGHT && newDirection == Direction.LEFT);
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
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
            return 31 * x + y;
        }
    }
}