import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    // A01
    public static void main(String[] args) {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        // Additional deterministic moves can be performed here
    }

    // A02, A03, A04, A05, A06, A07, A08, A09, A10, A11, A12, A13, A14
    public static class SnakeGame {
        private final int width;
        private final int height;
        private final Deque<Main.Point> body;
        private Main.Direction direction;
        private Main.Point food;
        private int score;
        private boolean gameOver;

        // A02
        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            this.body = new ArrayDeque<>();
            reset();
        }

        // A03
        public void reset() {
            body.clear();
            score = 0;
            gameOver = false;
            direction = Main.Direction.RIGHT;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Main.Point(cx, cy)); // Head
            body.addLast(new Main.Point(cx - 1, cy)); // Tail
            food = null; // No food initially
        }

        // A04
        public Main.Point getHeadPosition() {
            return body.peekFirst();
        }

        // A05
        public int getScore() {
            return score;
        }

        // A06
        public boolean isGameOver() {
            return gameOver;
        }

        // A07
        public void changeDirection(Main.Direction direction) {
            if ((this.direction == Main.Direction.UP && direction == Main.Direction.DOWN) ||
                (this.direction == Main.Direction.DOWN && direction == Main.Direction.UP) ||
                (this.direction == Main.Direction.LEFT && direction == Main.Direction.RIGHT) ||
                (this.direction == Main.Direction.RIGHT && direction == Main.Direction.LEFT)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        // A08
        public void move() {
            if (gameOver) {
                return;
            }

            Main.Point head = getHeadPosition();
            Main.Point newHead = getNextHeadPosition();

            // Check wall collision
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                gameOver = true;
                return;
            }

            // Check self collision
            if (body.contains(newHead)) {
                gameOver = true;
                return;
            }

            // Check food consumption
            if (food != null && newHead.equals(food)) {
                score++;
                food = null; // Clear food
                body.addFirst(newHead); // Grow snake
            } else {
                body.addFirst(newHead); // Advance head
                body.removeLast(); // Remove tail
            }
        }

        // Helper method to get next head position based on current direction
        private Main.Point getNextHeadPosition() {
            Main.Point head = getHeadPosition();
            switch (direction) {
                case UP:
                    return new Main.Point(head.x, head.y - 1);
                case DOWN:
                    return new Main.Point(head.x, head.y + 1);
                case LEFT:
                    return new Main.Point(head.x - 1, head.y);
                case RIGHT:
                    return new Main.Point(head.x + 1, head.y);
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        // A09
        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            Main.Point foodPosition = new Main.Point(x, y);
            if (body.contains(foodPosition)) {
                throw new IllegalArgumentException("Food position occupied by snake body");
            }
            food = foodPosition;
        }

        // A14
        public int getSnakeLength() {
            return body.size();
        }
    }

    // A10
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    // A11, A12, A13
    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Main.Point)) {
                return false;
            }
            Main.Point other = (Main.Point) obj;
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            return (x * 31) + y;
        }
    }
}