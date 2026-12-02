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
            // Should never reach here due to initialization in constructor
            return null;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction newDirection) {
            // Ignore immediate reversal directions
            if ((direction == Direction.UP && newDirection == Direction.DOWN)
                    || (direction == Direction.DOWN && newDirection == Direction.UP)
                    || (direction == Direction.LEFT && newDirection == Direction.RIGHT)
                    || (direction == Direction.RIGHT && newDirection == Direction.LEFT)) {
                return; // Ignore the request
            }
            direction = newDirection;
        }

        public void move() {
            if (gameOver) {
                return; // Game over, no more moves allowed
            }

            Point head = getHeadPosition();
            Point newHead = new Point(head.x, head.y);

            // Advance head in the current direction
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

            // Check wall collision (out of bounds)
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                gameOver = true;
                return; // Game over due to wall collision
            }

            // Check self collision (snake collides with body)
            if (body.contains(newHead)) {
                gameOver = true;
                return; // Game over due to self collision
            }

            // Check if the new head position has the food
            if (food != null && newHead.x == food.x && newHead.y == food.y) {
                score++; // Increase score
                food = null; // Remove consumed food
            } else {
                body.remove(); // Remove tail to keep body same size if no food was consumed
            }

            // Place new head at the beginning
            body.addLast(newHead);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            if (body.contains(new Main.Point(x, y))) {
                throw new IllegalArgumentException("Cannot set food on the snake body");
            }
            food = new Point(x, y); // Place new food
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    // A10 | Main.Direction | public enum Direction
    // Enum of possible movement directions
    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    // A11 | Main.Point | public Point(int x, int y)
    // Immutable coordinate point
    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        // Override hashCode to allow proper function of HashSet and contains
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + x;
            result = prime * result + y;
            return result;
        }

        // Override equals to allow proper function of HashSet and contains
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null) return false;
            if (getClass() != obj.getClass()) return false;
            Point other = (Point) obj;
            if (x != other.x) return false;
            if (y != other.y) return false;
            return true;
        }
    }
}