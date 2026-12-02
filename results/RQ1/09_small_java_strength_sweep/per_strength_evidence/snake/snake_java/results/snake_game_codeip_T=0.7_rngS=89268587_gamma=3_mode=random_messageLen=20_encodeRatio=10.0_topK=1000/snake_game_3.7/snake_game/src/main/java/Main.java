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
    // A10 | Main.Direction | public enum Direction
    // A11 | Main.Point | public Point(int x, int y)
    // A12 | Main.Point | public final int x
    // A13 | Main.Point | public final int y
    // A14 | Main.SnakeGame | public int getSnakeLength()

    public static class SnakeGame {
        // Grid boundaries
        private final int width;
        private final int height;

        // Snake body
        private Deque<Main.Point> body;
        // Current direction
        private Direction direction;
        // Food position
        private Point food;
        // Game score
        private int score;
        // Game over state
        private boolean gameOver;

        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            reset();
        }

        public void reset() {
            body = new ArrayDeque<>();
            score = 0;
            gameOver = false;
            food = null;
            direction = Direction.RIGHT;

            // Initial snake position: center of grid
            int centerX = width / 2;
            int centerY = height / 2;
            body.addFirst(new Main.Point(centerX, centerY)); // Head
            body.addFirst(new Main.Point(centerX - 1, centerY)); // Tail
        }

        public Point getHeadPosition() {
            if (!body.isEmpty()) {
                return body.peekLast();
            }
            return null; // Should never happen if initialized correctly
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (this.direction == Direction.UP && direction == Direction.DOWN ||
                this.direction == Direction.DOWN && direction == Direction.UP ||
                this.direction == Direction.LEFT && direction == Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction == Direction.LEFT) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return; // Game over, no more moves allowed
            }

            // Calculate new head position based on current direction
            Point head = getHeadPosition();
            Point newHead = new Point(head.x, head.y);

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

            // Check for collisions
            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return; // Game over due to collision
            }

            // Check if new head position is food
            if (food != null && newHead.x == food.x && newHead.y == food.y) {
                score++; // Increase score on eating food
                food = null; // Remove food
            } else {
                body.remove(); // Remove tail if no food was consumed
            }

            // Add new head position to the body
            body.addLast(newHead);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            if (body.contains(new Main.Point(x, y))) {
                throw new IllegalArgumentException("Food cannot be placed on the snake body");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        // Helper to check for wall collision
        private boolean isWallCollision(Point position) {
            return position.x < 0 || position.x >= width || position.y < 0 || position.y >= height;
        }

        // Helper to check for self collision
        private boolean isSelfCollision(Point position) {
            for (Point segment : body) {
                if (position.x == segment.x && position.y == segment.y) {
                    return true;
                }
            }
            return false;
        }
    }

    // A10 | Main.Direction | public enum Direction
    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    // A11 | Main.Point | public Point(int x, int y)
    // A12 | Main.Point | public final int x
    // A13 | Main.Point | public final int y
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
}