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

    // Core game state owner: grid bounds, snake body, direction, food, score, game-over; movement and collision rules
    public static class SnakeGame {
        private int width;
        private int height;
        private Deque<Main.Point> body;
        private Main.Direction direction;
        private Main.Point food;
        private int score;
        private boolean gameOver;

        // Constructs a game with a width×height grid using 0-based coordinates.
        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            this.reset();
        }

        // Reinitializes to the same deterministic initial state as the constructor.
        public void reset() {
            this.body = new ArrayDeque<>();
            int centerX = this.width / 2;
            int centerY = this.height / 2;
            this.body.addFirst(new Main.Point(centerX, centerY)); // Head
            this.body.addLast(new Main.Point(centerX - 1, centerY)); // Tail
            this.direction = Main.Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        // Returns the current head position as a Point.
        public Main.Point getHeadPosition() {
            return this.body.getFirst();
        }

        // Returns current score.
        public int getScore() {
            return this.score;
        }

        // Returns true if the game has ended due to wall or self collision.
        public boolean isGameOver() {
            return this.gameOver;
        }

        // Updates the intended movement direction unless the requested direction is the immediate opposite.
        public void changeDirection(Main.Direction direction) {
            if (this.canChangeDirection(direction)) {
                this.direction = direction;
            }
        }

        // Advances the head one cell in the current direction.
        public void move() {
            if (this.gameOver) {
                return;
            }

            Main.Point head = this.getHeadPosition();
            Main.Point newHead = this.calculateNewHead(head);

            if (this.isCollision(newHead)) {
                this.gameOver = true;
            } else {
                this.body.addFirst(newHead);
                if (newHead.equals(this.food)) {
                    this.score++;
                    this.food = null; // Clear food after consumption
                } else {
                    this.body.removeLast(); // Remove tail if no food is consumed
                }
            }
        }

        // Places food at the given coordinate.
        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= this.width || y < 0 || y >= this.height || this.body.contains(new Main.Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = new Main.Point(x, y);
        }

        // Returns the number of segments in the snake body.
        public int getSnakeLength() {
            return this.body.size();
        }

        // Helper method to calculate the new head position based on the current direction.
        private Main.Point calculateNewHead(Main.Point head) {
            int newX = head.x;
            int newY = head.y;

            switch (this.direction) {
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

            return new Main.Point(newX, newY);
        }

        // Helper method to check if a direction can be changed.
        private boolean canChangeDirection(Main.Direction newDirection) {
            if (this.direction == Main.Direction.UP && newDirection == Main.Direction.DOWN ||
                this.direction == Main.Direction.DOWN && newDirection == Main.Direction.UP ||
                this.direction == Main.Direction.LEFT && newDirection == Main.Direction.RIGHT ||
                this.direction == Main.Direction.RIGHT && newDirection == Main.Direction.LEFT) {
                return false;
            }
            return true;
        }

        // Helper method to check for wall or self collision.
        private boolean isCollision(Main.Point newHead) {
            if (newHead.x < 0 || newHead.x >= this.width || newHead.y < 0 || newHead.y >= this.height) {
                return true; // Wall collision
            }
            if (this.body.contains(newHead)) {
                return true; // Self collision
            }
            return false;
        }
    }

    // Enum of movement directions with constants UP, DOWN, LEFT, RIGHT.
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    // Immutable coordinate value object with 0-based fields x and y.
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
            Main.Point point = (Main.Point) obj;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }
}