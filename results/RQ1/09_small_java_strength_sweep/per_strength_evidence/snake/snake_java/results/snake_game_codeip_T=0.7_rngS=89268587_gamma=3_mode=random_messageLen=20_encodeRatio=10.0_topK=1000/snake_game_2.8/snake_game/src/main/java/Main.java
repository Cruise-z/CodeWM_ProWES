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

    // Core game logic
    public static class SnakeGame {
        private static final int INITIAL_SNAKE_LENGTH = 2;
        private static final Main.Direction DEFAULT_DIRECTION = Main.Direction.RIGHT;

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
            reset();
        }

        // Reinitializes to the same deterministic initial state as the constructor.
        public void reset() {
            body = new ArrayDeque<>();
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            food = null;
            int centerX = width / 2;
            int centerY = height / 2;
            body.addFirst(new Main.Point(centerX, centerY));
            body.addFirst(new Main.Point(centerX - 1, centerY));
        }

        // Returns the current head position as a Point.
        public Main.Point getHeadPosition() {
            return body.peekFirst();
        }

        // Returns current score.
        public int getScore() {
            return score;
        }

        // Returns true if the game has ended.
        public boolean isGameOver() {
            return gameOver;
        }

        // Updates the intended movement direction unless the requested direction is the immediate opposite.
        public void changeDirection(Main.Direction direction) {
            if ((this.direction == Main.Direction.UP && direction == Main.Direction.DOWN)
                    || (this.direction == Main.Direction.DOWN && direction == Main.Direction.UP)
                    || (this.direction == Main.Direction.LEFT && direction == Main.Direction.RIGHT)
                    || (this.direction == Main.Direction.RIGHT && direction == Main.Direction.LEFT)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        // Advances the head one cell in the current direction.
        public void move() {
            if (gameOver) {
                return;
            }

            Main.Point head = getHeadPosition();
            Main.Point newHead = new Main.Point(head.x, head.y);

            switch (direction) {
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

            // Check if the new head equals the food position
            if (food != null && newHead.x == food.x && newHead.y == food.y) {
                score++;
                food = null; // Clear food
            } else {
                body.removeLast(); // Remove tail to maintain length if no food was consumed
            }

            body.addFirst(newHead); // Add new head position
        }

        // Sets food at the given coordinate.
        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Main.Point point : body) {
                if (point.x == x && point.y == y) {
                    throw new IllegalArgumentException("Food cannot be placed on the snake body");
                }
            }
            food = new Main.Point(x, y);
        }

        // Returns the number of segments in the snake body.
        public int getSnakeLength() {
            return body.size();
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