// src/main/java/Main.java

import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    // A01 | Main | public static void main(String[] args)
    public static void main(String[] args) {
        // Create a demo SnakeGame with a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Change direction to right (default is already right)
        game.changeDirection(Main.Direction.RIGHT);
        // Perform some deterministic moves
        for (int i = 0; i < 4; i++) {
            game.move();
        }
        // Additional move to demonstrate food consumption
        game.setFoodPosition(3, 2);
        game.move();
        // Return normally without any persistent global state modified
    }

    // A02 | Main.SnakeGame | public SnakeGame(int width, int height)
    // A03 | Main.SnakeGame | public void reset()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A10 | Main.SnakeGame | public int getSnakeLength()

    // Core game logic and state managed here
    public static class SnakeGame {
        private static final int INITIAL_LENGTH = 2;
        private static final Main.Point INITIAL_FOOD_POSITION = new Main.Point(-1, -1);

        private final int width;
        private final int height;
        private final Deque<Main.Point> body;
        private Main.Point food;
        private Direction direction;
        private int score;
        private boolean gameOver;

        public SnakeGame(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Width and height must be greater than 0");
            }
            this.width = width;
            this.height = height;
            this.reset();
        }

        public void reset() {
            // Initialize body with initial length centered on the grid
            body.clear();
            int centerX = this.width / 2;
            int centerY = this.height / 2;
            for (int i = 0; i < INITIAL_LENGTH; i++) {
                this.body.addFirst(new Main.Point(centerX - i, centerY));
            }
            // Initial settings
            food = INITIAL_FOOD_POSITION;
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
        }

        public Main.Point getHeadPosition() {
            if (body.isEmpty()) return new Main.Point(0, 0);
            else return body.peek();
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public int getSnakeLength() {
            return body.size();
        }

        public void changeDirection(Direction newDirection) {
            if ((direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
                (direction == Direction.RIGHT && newDirection == Direction.LEFT) ||
                (direction == Direction.UP && newDirection == Direction.DOWN) ||
                (direction == Direction.DOWN && newDirection == Direction.UP)) {
                return; // Ignore immediate reversal directions
            }
            direction = newDirection;
        }

        public void move() {
            if (isGameOver()) return;

            // Calculate next head position based on direction
            Main.Point head = getHeadPosition();
            Main.Point newHead = new Main.Point(head.x, head.y);
            switch(direction) {
                case RIGHT:
                    newHead.x += 1; break;
                case LEFT:
                    newHead.x -= 1; break;
                case UP:
                    newHead.y -= 1; break;
                case DOWN:
                    newHead.y += 1; break;
            }

            // Check for collisions
            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
            } else {
                // Check if new head is on the food
                if (isFoodCollision(newHead)) {
                    score++;
                    food = INITIAL_FOOD_POSITION; // Remove consumed food
                    body.addFirst(newHead);        // Grow snake size
                } else {
                    body.addFirst(newHead);        // Advance head position
                    body.removeLast();             // Remove tail to maintain length
                }
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position (out of bounds)");
            }
            if (body.contains(new Main.Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position (occupied by snake body)");
            }
            food = new Main.Point(x, y);
        }

        // Helper functions to check for collisions
        private boolean isWallCollision(Main.Point point) {
            return (point.x < 0) || (point.x >= width) || (point.y < 0) || (point.y >= height);
        }

        private boolean isSelfCollision(Main.Point point) {
            for (Main.Point snakeSegment : body) {
                if (snakeSegment.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isFoodCollision(Main.Point point) {
            if (food == null) return false;
            else return food.equals(point);
        }
    }

    // A10 | Main.Direction | public enum Direction
    // Enum of possible movement directions used by SnakeGame.changeDirection()

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;

        // Additional direction logic can be implemented here as needed
    }

    // A11 | Main.Point | public Point(int x, int y)
    // A12 | Main.Point | public final int x
    // A13 | Main.Point | public final int y
    // Immutable coordinate point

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
            if (o == null || getClass() != o.getClass()) return false;
            Point that = (Point) o;
            return x == that.x && y == that.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }
}