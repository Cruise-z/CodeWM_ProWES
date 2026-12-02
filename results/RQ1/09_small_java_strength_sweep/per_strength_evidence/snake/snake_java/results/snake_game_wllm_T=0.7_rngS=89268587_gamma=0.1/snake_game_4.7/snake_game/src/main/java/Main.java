
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);
        
        // Perform a few deterministic moves
        game.move(); // Move right (default direction)
        game.changeDirection(Direction.LEFT); // Ignored due to immediate reversal
        game.move(); // Move right (from (2,2) to (3,2))
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Consume food at (3,2), score becomes 1, length becomes 3
        
        // Verify state after demo
        assert game.getHeadPosition().x == 3 && game.getHeadPosition().y == 2 : "Incorrect head position";
        assert game.getScore() == 1 : "Incorrect score";
        assert !game.isGameOver() : "Game should not be over";
        assert game.getSnakeLength() == 3 : "Incorrect snake length";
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
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            reset();
        }

        public void reset() {
            body.clear();
            score = 0;
            gameOver = false;
            food = null;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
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
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = nextHeadPosition(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                // Consume food
                score++;
                food = null;
            } else {
                // Shift body
                body.removeLast();
            }
        }

        private Point nextHeadPosition(Point head) {
            int newX = head.x;
            int newY = head.y;
            switch (direction) {
                case UP:
                    newY--;
                    break;
                case DOWN:
                    newY++;
                    break;
                case LEFT:
                    newX--;
                    break;
                case RIGHT:
                    newX++;
                    break;
            }
            return new Point(newX, newY);
        }

        private boolean isCollision(Point newHead) {
            // Wall collision
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                return true;
            }
            // Self collision
            for (Point point : body) {
                if (newHead.equals(point)) {
                    return true;
                }
            }
            return false;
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
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean oppositeDirection(Direction a, Direction b) {
            return (a == Direction.UP && b == Direction.DOWN) ||
                   (a == Direction.DOWN && b == Direction.UP) ||
                   (a == Direction.LEFT && b == Direction.RIGHT) ||
                   (a == Direction.RIGHT && b == Direction.LEFT);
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