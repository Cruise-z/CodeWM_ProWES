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
        // Final state of the game after the demo
        // At this point, score should be 1, length should be 3
    }

    // A10 | Main.Direction | public enum Direction
    public enum Direction {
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
            if (!(obj instanceof Point)) return false;
            Point other = (Point) obj;
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            return x * 31 + y;
        }
    }

    // A02 | Main.SnakeGame | public SnakeGame(int width, int height)
    // A03 | Main.SnakeGame | public void reset()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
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
            return null; // Should never happen if the game is properly initialized
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction newDirection) {
            if (isOpposite(newDirection, direction)) {
                return; // Ignore immediate reversal
            }
            direction = newDirection;
        }

        public void move() {
            if (gameOver) {
                return; // Game over, do nothing
            }

            Point head = getHeadPosition();
            Point newHead = moveHead(head, direction);

            // Check wall collision
            if (isOutOfBounds(newHead)) {
                gameOver = true;
                return;
            }

            // Check self collision
            if (body.contains(newHead)) {
                gameOver = true;
                return;
            }

            // Check food consumption
            if (food != null && food.equals(newHead)) {
                score++;
                food = null; // Eat the food
            } else {
                // Remove tail if no food was consumed
                body.removeLast();
            }

            // Add new head position
            body.addFirst(newHead);
        }

        public void setFoodPosition(int x, int y) {
            Point newFood = new Point(x, y);
            if (isOutOfBounds(newFood) || body.contains(newFood)) {
                throw new IllegalArgumentException("Invalid food position: " + newFood);
            }
            food = newFood;
        }

        public int getSnakeLength() {
            return body.size();
        }

        // Helper method to move the head in the given direction
        private Point moveHead(Point currentHead, Direction dir) {
            switch(dir) {
                case UP:
                    return new Point(currentHead.x, currentHead.y - 1);
                case DOWN:
                    return new Point(currentHead.x, currentHead.y + 1);
                case LEFT:
                    return new Point(currentHead.x - 1, currentHead.y);
                case RIGHT:
                    return new Point(currentHead.x + 1, currentHead.y);
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        // Helper method to check if the new head is out of bounds
        private boolean isOutOfBounds(Point p) {
            return p.x < 0 || p.x >= width || p.y < 0 || p.y >= height;
        }

        // Helper method to check if two directions are opposite
        private boolean isOpposite(Direction d1, Direction d2) {
            if (d1 == Direction.LEFT && d2 == Direction.RIGHT) return true;
            if (d1 == Direction.RIGHT && d2 == Direction.LEFT) return true;
            if (d1 == Direction.UP && d2 == Direction.DOWN) return true;
            if (d1 == Direction.DOWN && d2 == Direction.UP) return true;
            return false;
        }
    }
}