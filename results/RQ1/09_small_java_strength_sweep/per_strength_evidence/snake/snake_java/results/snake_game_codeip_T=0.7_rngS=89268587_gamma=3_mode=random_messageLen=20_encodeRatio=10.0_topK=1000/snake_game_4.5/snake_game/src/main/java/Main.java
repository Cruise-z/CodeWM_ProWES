// src/main/java/Main.java

import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    // Directions enumeration
    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;

        // Function to check if two directions are opposite to each other
        public boolean isOpposite(Direction other) {
            if (this == Direction.UP) return other == Direction.DOWN;
            if (this == Direction.DOWN) return other == Direction.UP;
            if (this == Direction.LEFT) return other == Direction.RIGHT;
            if (this == Direction.RIGHT) return other == Direction.LEFT;
            return false;
        }
    }

    // Immutable Point class to represent coordinates on the grid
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
            if (!(obj instanceof Point)) return false;
            Point other = (Point) obj;
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            int hash = 7;
            hash = 71 * hash + this.x;
            hash = 71 * hash + this.y;
            return hash;
        }
    }

    // SnakeGame class to manage the game logic and state
    public static class SnakeGame {
        // Constants
        public static final int INITIAL_LENGTH = 2;
        public static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

        // Game state properties
        private final Deque<Point> body;
        private Direction direction;
        private Point food;
        private Point head;
        private Point tail;
        private int score;
        private boolean gameOver;
        private final int width;
        private final int height;

        // Constructor
        public SnakeGame(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Width and height must be greater than 0");
            }
            this.width = width;
            this.height = height;
            body = new ArrayDeque<>(INITIAL_LENGTH);
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            reset();
        }

        // Resets the game to the initial state
        public void reset() {
            body.clear();
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            food = null;
            Point cx = new Point(width / 2, height / 2);
            body.addFirst(cx);
            body.addFirst(new Point(cx.x - 1, cx.y));
            head = cx;
            tail = new Point(cx.x - 1, cx.y);
        }

        // Returns the current head position as a point
        public Point getHeadPosition() {
            if (body.peek() != null) {
                return new Point(body.peek().x, body.peek().y);
            }
            return null; // Should not happen if the game is initialized properly
        }

        // Returns the current score
        public int getScore() {
            return score;
        }

        // Returns if the game is over or not
        public boolean isGameOver() {
            return gameOver;
        }

        // Update the intended movement direction unless the new direction
        // is the opposite of the current
        public void changeDirection(Direction newDir) {
            if (!direction.isOpposite(newDir)) {
                this.direction = newDir;
            }
        }

        // Moves the game's state according to the game's rules:
        //  1. Advances the head one cell in the direction.
        //  2. Checks collisions: wall and self collision in that order.
        //  3. On wall/self collision, gameOver=true and state unchanged
        //     (other than gameOver).
        //  4. On food, consume food: tail remains (length +1)
        //     score++, clear food, leave state unchanged (other than food, score,
        //     gameOver).
        //  5. Else: remove last tail, move the body
        public void move() {
            if (isGameOver()) return;

            // Calculate next head position based on the direction
            Point newHead = new Point(head.x, head.y);
            if (direction == Direction.UP) {
                newHead = new Point(newHead.x, newHead.y - 1);
            } else if (direction == Direction.DOWN) {
                newHead = new Point(newHead.x, newHead.y + 1);
            } else if (direction == Direction.LEFT) {
                newHead = new Point(newHead.x - 1, newHead.y);
            } else { // direction == Direction.RIGHT
                newHead = new Point(newHead.x + 1, newHead.y);
            }

            // Check wall collision (out of bounds check)
            if (newHead.x < 0 || newHead.x >= width ||
                newHead.y < 0 || newHead.y >= height) {
                gameOver = true;
                return;
            }

            // Check self collision (body contains head)
            if (body.contains(newHead)) {
                gameOver = true;
                return;
            }

            // Check if the new head position has the food
            if (newHead.equals(food)) {
                score++;
            } else {
                // Remove the last element in body if no food is found
                Point oldTail = body.removeLast();
                this.tail = oldTail; // Update tail to the new end of deque
            }

            // Add the new head position as the new front
            body.addFirst(newHead);
            head = newHead; // Update the reference

            // Check if the new head position has the food
            if (newHead.equals(food)) {
                food = null; // Remove consumed food
            }
        }

        // Sets food at the new coordinates, if valid.
        public void setFoodPosition(int x, int y) {
            Point newFood = new Point(x, y);

            // Ensure food is within boundaries and does not intersect with body
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(newFood)) {
                throw new IllegalArgumentException(
                        String.format("Invalid Food coordinates (%d,%d)", x, y)
                );
            }

            food = newFood;
        }

        // Returns the number of segments in the body
        public int getSnakeLength() {
            return body.size();
        }
    }

    // Runtime entrypoint for the SnakeGame demonstration and test
    public static void main(String[] args) {
        // Create and demonstrate SnakeGame with some deterministic moves

        // Initialize a 5x5 grid game
        Main.SnakeGame gameDemo = new Main.SnakeGame(5, 5);
        // Change direction
        // gameDemo.changeDirection(Main.Direction.LEFT); // This would have no effect
        // Advance the game (one move RIGHT)
        gameDemo.move();

        // Example food setup and consumption scenario
        // Place food at (3, 2), which matches a potential head move
        try {
            gameDemo.setFoodPosition(3, 2);
        } catch (IllegalArgumentException e) {
            e.printStackTrace(System.out);
        }
        // Advance the game (one move RIGHT)
        gameDemo.move();

        // Verify state after consuming a food item:
        // Head should now match food location
        // Score should have incremented to 1
        // Body size should have grown by a segment, length=3
        // Game over should still be false
    }
}