// src/main/java/Main.java

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    // Entry point: creates a small demo SnakeGame, performs a few deterministic moves, and returns normally.
    public static void main(String[] args) {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        // Additional deterministic moves for demo purposes
        game.changeDirection(Main.Direction.DOWN);
        game.move();
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        game.changeDirection(Main.Direction.UP);
        game.move();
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

        // Reinitializes to the same deterministic initial state as the constructor
        public void reset() {
            this.body = new ArrayDeque<>();
            int cx = this.width / 2;
            int cy = this.height / 2;
            this.body.addFirst(new Main.Point(cx, cy));       // Head
            this.body.addLast(new Main.Point(cx - 1, cy));     // Tail
            this.direction = Main.Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null; // No food initially
        }

        // Returns the current head position as a Point.
        public Main.Point getHeadPosition() {
            return this.body.peekFirst();
        }

        // Returns current score. Increments by 1 exactly when the head enters the food position during a move.
        public int getScore() {
            return this.score;
        }

        // Returns true if the game has ended due to wall or self collision.
        public boolean isGameOver() {
            return this.gameOver;
        }

        // Updates the intended movement direction unless the requested direction is the immediate opposite of the current direction.
        public void changeDirection(Main.Direction direction) {
            if ((this.direction == Main.Direction.UP && direction == Main.Direction.DOWN) ||
                (this.direction == Main.Direction.DOWN && direction == Main.Direction.UP) ||
                (this.direction == Main.Direction.LEFT && direction == Main.Direction.RIGHT) ||
                (this.direction == Main.Direction.RIGHT && direction == Main.Direction.LEFT)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        // Advances the head one cell in the current direction.
        public void move() {
            if (this.gameOver) {
                return;
            }

            Main.Point head = this.getHeadPosition();
            Main.Point newHead = new Main.Point(head.x, head.y);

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

            // Check if new head position is on the food
            if (this.food != null && this.food.equals(newHead)) {
                this.score++;
                this.food = null; // Clear the food
            } else {
                this.body.removeLast(); // Remove the tail if no food was consumed
            }

            // Add new head position to the body
            this.body.addFirst(newHead);
        }

        // Deterministic fixture: places food at the given coordinate.
        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= this.width || y < 0 || y >= this.height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            if (this.body.stream().anyMatch(p -> p.x == x && p.y == y)) {
                throw new IllegalArgumentException("Food position occupied by snake segment");
            }
            this.food = new Main.Point(x, y);
        }

        // Returns the number of segments in the snake body.
        public int getSnakeLength() {
            return this.body.size();
        }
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

    // Enum of movement directions with constants UP, DOWN, LEFT, RIGHT.
    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}