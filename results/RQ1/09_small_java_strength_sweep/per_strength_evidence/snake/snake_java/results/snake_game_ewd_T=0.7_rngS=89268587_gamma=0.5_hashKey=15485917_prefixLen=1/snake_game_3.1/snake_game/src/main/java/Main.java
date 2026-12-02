import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        game.move();
        // Demo: Advance, check collisions, update body/score
        // Additional moves and tests can be performed here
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
            if (this == o) return true;
            if (!(o instanceof Point)) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }

        @Override
        public String toString() {
            return "Point(" + x + ", " + y + ")";
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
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
            body = new ArrayDeque<>();
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));       // head
            body.addLast(new Point(cx - 1, cy));     // tail
            food = null;                            // no food initially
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
            if (!isImmediateReversal(this.direction, direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point currentHead = getHeadPosition();
            Point newHead = getNextHead(currentHead);

            if (!isValidMove(newHead)) {
                gameOver = true;
                return;
            }

            if (newHead.equals(food)) {
                eatFood();
            } else {
                body.removeLast(); // Move tail forward
            }
            body.addFirst(newHead); // Move head forward
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            if (body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Food position is occupied by snake");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point getNextHead(Point currentHead) {
            switch (direction) {
                case UP:
                    return new Point(currentHead.x, currentHead.y - 1);
                case DOWN:
                    return new Point(currentHead.x, currentHead.y + 1);
                case LEFT:
                    return new Point(currentHead.x - 1, currentHead.y);
                case RIGHT:
                    return new Point(currentHead.x + 1, currentHead.y);
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isValidMove(Point newHead) {
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                return false; // Wall collision
            }
            if (body.contains(newHead)) {
                return false; // Self collision
            }
            return true; // Valid move
        }

        private void eatFood() {
            score += 1;
            // Keep the tail to grow
            // No need to remove the tail in this case
            food = null; // Clear food
        }

        private boolean isImmediateReversal(Direction current, Direction newDirection) {
            switch (current) {
                case UP:
                    return newDirection == Direction.DOWN;
                case DOWN:
                    return newDirection == Direction.UP;
                case LEFT:
                    return newDirection == Direction.RIGHT;
                case RIGHT:
                    return newDirection == Direction.LEFT;
                default:
                    return false;
            }
        }
    }
}