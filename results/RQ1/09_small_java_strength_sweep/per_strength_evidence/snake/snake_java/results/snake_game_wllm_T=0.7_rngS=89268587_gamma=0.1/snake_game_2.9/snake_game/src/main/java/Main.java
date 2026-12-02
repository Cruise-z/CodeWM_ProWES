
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
        game.move(); // Move right into food
        
        // Verify state after moves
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
        
        // Additional test: check wall collision
        game.changeDirection(Direction.UP);
        game.move();
        game.move();
        game.move();
        game.move(); // Move into wall
        assert game.isGameOver();
        
        // Additional test: check self collision
        game.reset();
        game.changeDirection(Direction.RIGHT);
        game.move();
        game.move();
        game.changeDirection(Direction.DOWN);
        game.move();
        game.changeDirection(Left);
        game.move();
        game.changeDirection(Direction.UP);
        game.move(); // Move into self
        assert game.isGameOver();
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
            this.body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
            direction = Direction.RIGHT;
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
            Point newHead = new Point(0, 0);

            switch (direction) {
                case UP:
                    newHead = new Point(head.x, head.y - 1);
                    break;
                case DOWN:
                    newHead = new Point(head.x, head.y + 1);
                    break;
                case LEFT:
                    newHead = new Point(head.x - 1, head.y);
                    break;
                case RIGHT:
                    newHead = new Point(head.x + 1, head.y);
                    break;
            }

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

            // Add new head
            body.addFirst(newHead);

            // Check for food consumption
            if (food != null && newHead.equals(food)) {
                score++;
                food = null; // Food consumed
            } else {
                // Remove tail
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point point : body) {
                if (point.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position occupied by snake");
                }
            }
            food = new Point(x, y);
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
            if (obj == null || getClass() != obj.getClass()) return false;
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}