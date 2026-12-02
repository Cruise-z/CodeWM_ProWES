import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    // Entry point: creates a small demo SnakeGame, performs a few deterministic moves, and returns normally.
    public static void main(String[] args) {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Deterministic demo: advance, check collisions, update body/score
    }

    // Immutable coordinate value object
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

    // Enum of movement directions
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    // Core game state owner
    public static class SnakeGame {
        private int width;
        private int height;
        private Deque<Point> body;
        private Direction direction;
        private Point food;
        private int score;
        private boolean gameOver;

        // Constructs a game with a width×height grid using 0-based coordinates.
        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            this.reset();
        }

        // Reinitializes to the same deterministic initial state as the constructor
        public void reset() {
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            int cx = this.width / 2;
            int cy = this.height / 2;
            this.body = new ArrayDeque<>();
            this.body.addFirst(new Point(cx, cy)); // head
            this.body.addLast(new Point(cx - 1, cy)); // tail
            this.food = null; // No food initially
        }

        // Returns the current head position as a Point
        public Point getHeadPosition() {
            return this.body.getFirst();
        }

        // Returns current score
        public int getScore() {
            return this.score;
        }

        // Returns true if the game has ended due to wall or self collision
        public boolean isGameOver() {
            return this.gameOver;
        }

        // Updates the intended movement direction unless the requested direction is the immediate opposite
        public void changeDirection(Direction direction) {
            if (this.direction == Direction.UP && direction == Direction.DOWN ||
                this.direction == Direction.DOWN && direction == Direction.UP ||
                this.direction == Direction.LEFT && direction == Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction == Direction.LEFT) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        // Advances the head one cell in the current direction
        public void move() {
            if (this.gameOver) {
                return;
            }

            Point head = this.getHeadPosition();
            Point newHead = new Point(head.x, head.y);

            switch (this.direction) {
                case UP:
                    newHead.y--;
                    break;
                case DOWN:
                    newHead.y++;
                    break;
                case LEFT:
                    newHead.x--;
                    break;
                case RIGHT:
                    newHead.x++;
                    break;
            }

            // Check for wall collision
            if (newHead.x < 0 || newHead.x >= this.width || newHead.y < 0 || newHead.y >= this.height) {
                this.gameOver = true;
                return;
            }

            // Check for self collision
            if (this.body.contains(newHead)) {
                this.gameOver = true;
                return;
            }

            // Check if the new head equals the food position
            if (this.food != null && newHead.equals(this.food)) {
                this.score++;
                this.body.addFirst(newHead); // Grow by keeping tail
                this.food = null; // Clear food
            } else {
                this.body.addFirst(newHead); // Add new head
                this.body.removeLast(); // Remove tail
            }
        }

        // Places food at the given coordinate
        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= this.width || y < 0 || y >= this.height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            Point foodPosition = new Point(x, y);
            if (this.body.contains(foodPosition)) {
                throw new IllegalArgumentException("Food position occupied by snake body");
            }
            this.food = foodPosition;
        }

        // Returns the number of segments in the snake body
        public int getSnakeLength() {
            return this.body.size();
        }
    }
}