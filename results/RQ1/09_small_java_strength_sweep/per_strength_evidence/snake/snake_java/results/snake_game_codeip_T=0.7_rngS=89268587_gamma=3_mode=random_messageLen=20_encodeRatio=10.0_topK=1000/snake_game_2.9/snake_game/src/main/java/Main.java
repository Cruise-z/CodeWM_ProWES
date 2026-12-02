// src/main/java/Main.java

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    // Entry point: creates a small demo SnakeGame, performs a few deterministic moves, and returns normally.
    public static void main(String[] args) {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        // Additional deterministic demo moves can be added here
    }

    // Nested static class representing the Snake Game
    public static class SnakeGame {
        private final int width;
        private final int height;
        private final Deque<Main.Point> body;
        private Main.Direction direction;
        private Main.Point food;
        private int score;
        private boolean gameOver;

        // Constructs a game with a width × height grid using 0-based coordinates.
        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            this.body = new ArrayDeque<>();
            this.reset();
        }

        // Reinitializes to the same deterministic initial state as the constructor
        public void reset() {
            this.gameOver = false;
            this.score = 0;
            this.direction = Main.Direction.RIGHT;
            this.body.clear();
            int centerX = this.width / 2;
            int centerY = this.height / 2;
            this.body.addFirst(new Main.Point(centerX, centerY)); // Head
            this.body.addLast(new Main.Point(centerX - 1, centerY)); // Tail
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
            if (this.direction == Main.Direction.UP && direction == Main.Direction.DOWN ||
                this.direction == Main.Direction.DOWN && direction == Main.Direction.UP ||
                this.direction == Main.Direction.LEFT && direction == Main.Direction.RIGHT ||
                this.direction == Main.Direction.RIGHT && direction == Main.Direction.LEFT) {
                return; // Ignore immediate reversal request
            }
            this.direction = direction;
        }

        // Advances the head one cell in the current direction.
        public void move() {
            if (this.gameOver) {
                return; // Do nothing if the game is over
            }

            Main.Point head = this.getHeadPosition();
            Main.Point newHead = new Main.Point(head.x, head.y);

            // Advance head position based on the direction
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

            // Check if the new head position contains food
            if (this.food != null && newHead.x == this.food.x && newHead.y == this.food.y) {
                this.score++;
                this.food = null; // Clear the food
            } else {
                this.body.removeLast(); // Remove the tail to maintain length if no food is consumed
            }

            // Add the new head position to the body
            this.body.addFirst(newHead);
        }

        // Sets food at the given coordinate.
        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= this.width || y < 0 || y >= this.height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            Main.Point foodPosition = new Main.Point(x, y);
            if (this.body.contains(foodPosition)) {
                throw new IllegalArgumentException("Food cannot be placed on the snake body");
            }
            this.food = foodPosition;
        }

        // Returns the number of segments in the snake body.
        public int getSnakeLength() {
            return this.body.size();
        }
    }

    // Immutable coordinate value object
    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    // Enum of movement directions
    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}