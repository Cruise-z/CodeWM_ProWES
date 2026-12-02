// src/main/java/Main.java

import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    // A01 | Main | public static void main(String[] args)
    public static void main(String[] args) {
        // Create a demo SnakeGame with a 5x5 grid
        SnakeGame game = new SnakeGame(5, 5);
        // Initial moves to demonstrate functionality
        game.changeDirection(Direction.RIGHT);
        game.move();
        // Additional moves to demonstrate food consumption
        game.setFoodPosition(3, 2);
        game.move();
        // Final state of game after demo moves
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

    // A02 | Main.SnakeGame | public SnakeGame(int width, int height)
    // A03 | Main.SnakeGame | public void reset()
    // A04 | Main.SnakeGame | public Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A07 | Main.SnakeGame | public void changeDirection(Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A14 | Main.SnakeGame | public int getSnakeLength()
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
            body = new ArrayDeque<>();
            body.addFirst(new Point(width / 2, height / 2));
            body.addFirst(new Point((width / 2) - 1, height / 2));
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
        }

        public Point getHeadPosition() {
            if (!body.isEmpty()) {
                return body.peekFirst();
            }
            return null; // Should never happen if initialized properly
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction newDirection) {
            if ((direction == Direction.UP && newDirection == Direction.DOWN)
                    || (direction == Direction.DOWN && newDirection == Direction.UP)
                    || (direction == Direction.LEFT && newDirection == Direction.RIGHT)
                    || (direction == Direction.RIGHT && newDirection == Direction.LEFT)) {
                return; // Ignore immediate reversal
            }
            direction = newDirection;
        }

        public void move() {
            if (gameOver) {
                return; // Game over; no more moves allowed
            }

            Point head = getHeadPosition();
            Point newHead = new Point(head.x, head.y);

            // Advance the head in the current direction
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

            // Check wall collision
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                gameOver = true;
                return; // Hit the wall; game over
            }

            // Check self collision (but don't check the last element, which will be removed anyway)
            for (Point part : new ArrayDeque<>(body.subList(0, body.size() - 1))) {
                if (part.equals(newHead)) {
                    gameOver = true;
                    return; // Hit the body; game over
                }
            }

            // Check if the new head is on the food
            if (food != null && food.equals(newHead)) {
                score++;
                food = null; // Eat the food
            } else {
                body.removeLast(); // Remove the tail to move the body forward
            }

            body.addFirst(newHead); // Place the new head at the front
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position: x and y must be within grid boundaries");
            }
            Point newFood = new Point(x, y);
            if (body.contains(newFood)) {
                throw new IllegalArgumentException("Invalid food position: cannot be on the snake body");
            }
            food = newFood;
        }

        public int getSnakeLength() {
            return body.size();
        }
    }
}