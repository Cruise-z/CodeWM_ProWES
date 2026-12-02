// src/main/java/Main.java

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    // Entry point
    public static void main(String[] args) {
        // Create a small demo SnakeGame
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Change direction to right (default direction)
        game.changeDirection(Main.Direction.RIGHT);
        // Perform a move
        game.move();
        // Another move
        game.move();
        // Reset the game
        game.reset();
        // Place food at position (3, 2)
        game.setFoodPosition(3, 2);
        // Change direction to right
        game.changeDirection(Main.Direction.RIGHT);
        // Move to consume food
        game.move();
        // Verify score, length and head position
        assert game.getScore() == 1 : "Score should be 1";
        assert game.getSnakeLength() == 3 : "Length should be 3";
        assert game.getHeadPosition().equals(new Main.Point(3, 2)) : "Head position should be (3, 2)";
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

    // Enum of movement directions
    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    // Core game state owner
    public static class SnakeGame {
        private static final int DEFAULT_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

        private int width;
        private int height;
        private Deque<Main.Point> body;
        private Direction direction;
        private Main.Point food;
        private int score;
        private boolean gameOver;

        // Constructor
        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            reset();
        }

        // Resets game to initial state
        public void reset() {
            body = new ArrayDeque<>();
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            food = null;
            int startX = width / 2;
            int startY = height / 2;
            body.addFirst(new Main.Point(startX, startY));
            body.addFirst(new Main.Point(startX - 1, startY));
        }

        // Returns the current head position as a Point
        public Main.Point getHeadPosition() {
            return body.peekFirst();
        }

        // Returns the current score
        public int getScore() {
            return score;
        }

        // Returns the game-over state
        public boolean isGameOver() {
            return gameOver;
        }

        // Changes the direction if valid
        public void changeDirection(Main.Direction direction) {
            if (isOpposite(this.direction, direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        // Advances the game state by one move
        public void move() {
            if (gameOver) {
                return; // Game over, no more moves
            }

            Main.Point head = getHeadPosition();
            Main.Point newHead = getNextPosition(head);

            // Check wall collision
            if (isOutOfBoundaries(newHead)) {
                gameOver = true;
                return;
            }

            // Check self collision
            if (body.contains(newHead)) {
                gameOver = true;
                return;
            }

            // Check if the new head position contains food
            if (food != null && food.equals(newHead)) {
                score++;
                food = null; // Clear the food
            } else {
                body.removeLast(); // Remove the last segment if no food is consumed
            }

            body.addFirst(newHead); // Add the new head position
        }

        // Sets food at the specified position
        public void setFoodPosition(int x, int y) {
            Main.Point foodPosition = new Main.Point(x, y);
            if (!isValidFoodPosition(foodPosition)) {
                throw new IllegalArgumentException("Invalid food position: " + foodPosition);
            }
            food = foodPosition;
        }

        // Returns the length of the snake's body
        public int getSnakeLength() {
            return body.size();
        }

        // Helper to get next position based on direction
        private Main.Point getNextPosition(Main.Point head) {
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

        // Helper to check if the direction is opposite to the current direction
        private boolean isOpposite(Direction current, Direction newDirection) {
            if (current == Direction.UP && newDirection == Direction.DOWN ||
                current == Direction.DOWN && newDirection == Direction.UP ||
                current == Direction.LEFT && newDirection == Direction.RIGHT ||
                current == Direction.RIGHT && newDirection == Direction.LEFT) {
                return true;
            }
            return false;
        }

        // Helper to check if the new head position is out of boundaries
        private boolean isOutOfBoundaries(Main.Point newHead) {
            return newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height;
        }

        // Helper to check if the food position is valid
        private boolean isValidFoodPosition(Main.Point foodPosition) {
            if (isOutOfBoundaries(foodPosition)) {
                return false;
            }
            if (body.contains(foodPosition)) {
                return false;
            }
            return true;
        }
    }
}