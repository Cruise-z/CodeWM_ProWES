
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
        
        // Additional deterministic test: check wall collision
        game.setFoodPosition(4, 2);
        game.changeDirection(Direction.RIGHT);
        game.move(); // Eat food at (3, 2)
        game.move(); // Eat food at (4, 2)
        game.move(); // Move right into wall
        assert game.isGameOver();
        
        // Additional deterministic test: check self collision
        game.reset();
        game.setFoodPosition(3, 2);
        game.changeDirection(Direction.RIGHT);
        game.move(); // Eat food at (3, 2)
        game.move(); // Move right into body
        assert game.isGameOver();
        
        // Additional deterministic test: check ignoring immediate reversal
        game.reset();
        game.changeDirection(Direction.LEFT);
        assert game.getHeadPosition().equals(new Point(2, 2)); // Head position unchanged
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
            reset();
        }

        public void reset() {
            body.clear();
            score = 0;
            gameOver = false;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addLast(new Point(cx - 1, cy));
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

            if (outOfBounds(newHead) || selfCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null; // Food consumed
            } else {
                body.removeLast(); // Shift body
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

        private boolean oppositeDirection(Direction newDirection) {
            return (direction == Direction.UP && newDirection == Direction.DOWN) ||
                   (direction == Direction.DOWN && newDirection == Direction.UP) ||
                   (direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
                   (direction == Direction.RIGHT && newDirection == Direction.LEFT);
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean selfCollision(Point point) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(point)) {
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

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}