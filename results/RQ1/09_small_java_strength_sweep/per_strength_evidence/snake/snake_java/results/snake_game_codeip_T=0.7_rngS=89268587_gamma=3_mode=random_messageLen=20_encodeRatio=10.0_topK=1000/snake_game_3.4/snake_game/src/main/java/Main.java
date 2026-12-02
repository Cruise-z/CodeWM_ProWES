// src/main/java/Main.java

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    // Directions the snake can take.
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    // Immutable coordinate value object.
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

    // Core game state and rules.
    public static class SnakeGame {
        private final int width;
        private final int height;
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
            score = 0;
            gameOver = false;
            food = null;
            direction = Direction.RIGHT;
            body = new ArrayDeque<>();
            int centerX = width / 2;
            int centerY = height / 2;
            body.addFirst(new Point(centerX, centerY)); // Head
            body.addFirst(new Point(centerX - 1, centerY)); // Tail
        }

        public Point getHeadPosition() {
            if (!body.isEmpty()) {
                return body.peekLast();
            }
            return null; // Should not happen
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction newDirection) {
            if (isOpposite(newDirection, direction)) {
                return; // Ignore immediate reversal.
            }
            direction = newDirection;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = new Point(head.x, head.y);

            // Advance the head in the current direction.
            switch (direction) {
                case UP:
                    newHead = new Point(head.x, head.y - 1);
                    break;
                case DOWN:
                    newHead = new Point(head.x, head.y + 1);
                    break;
                case LEFT:
                    newHead = new Point(head.x - 1, head.y);
                    break;
                case RIGHT:
                    newHead = new Point(head.x + 1, head.y);
                    break;
            }

            // Check for collisions with walls or self.
            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            // Check if the new head position has the food.
            if (food != null && newHead.equals(food)) {
                score++;
                food = null; // Remove consumed food.
                body.addLast(newHead); // Grow snake.
            } else {
                body.addLast(newHead); // Advance head.
                body.removeFirst(); // Remove tail.
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food coordinates are out of bounds.");
            }
            Point newFood = new Point(x, y);
            if (body.contains(newFood)) {
                throw new IllegalArgumentException("Food cannot be placed on the snake body.");
            }
            food = newFood;
        }

        public int getSnakeLength() {
            return body.size();
        }

        // Helper function to check if the new direction is opposite to the current direction.
        private boolean isOpposite(Direction a, Direction b) {
            if (a == Direction.LEFT && b == Direction.RIGHT) return true;
            if (a == Direction.RIGHT && b == Direction.LEFT) return true;
            if (a == Direction.UP && b == Direction.DOWN) return true;
            if (a == Direction.DOWN && b == Direction.UP) return true;
            return false;
        }

        // Helper function to check for wall collision.
        private boolean isWallCollision(Point p) {
            return p.x < 0 || p.x >= width || p.y < 0 || p.y >= height;
        }

        // Helper function to check for self collision.
        private boolean isSelfCollision(Point p) {
            for (Point part : body) {
                if (p.equals(part)) {
                    return true;
                }
            }
            return false;
        }
    }

    // Runtime entrypoint for the SnakeGame demonstration.
    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        // Initial moves to demonstrate functionality.
        game.changeDirection(Direction.RIGHT); // Already set to RIGHT by default.
        game.move(); // Head should move to (3,2).
        game.setFoodPosition(3, 2);
        game.move(); // Snake consumes food, score becomes 1, length becomes 3.
        // Game state can now be queried, e.g., using getters.
        // game.getHeadPosition(), game.getScore(), game.isGameOver(), game.getSnakeLength()
    }
}