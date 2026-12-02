// src/main/java/Main.java

import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    // A01 | Main | public static void main(String[] args)
    public static void main(String[] args) {
        // Create a demo SnakeGame with a 5x5 grid
        SnakeGame game = new SnakeGame(5, 5);
        // Initial state: direction=RIGHT, score=0, gameOver=false, snake length=2, body at [(2, 2), (1, 2)]
        
        // Change direction to LEFT (will be ignored)
        game.changeDirection(Direction.LEFT); 
        // Move snake, which will go to (3, 2)
        game.move();
        
        // Output for verification purposes, not part of requirements
        // Should be cleaned up in production code
        // System.out.println("Head Position: " + game.getHeadPosition());
        // System.out.println("Score: " + game.getScore());
        // System.out.println("Game Over: " + game.isGameOver());
        // System.out.println("Snake Length: " + game.getSnakeLength());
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
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A14 | Main.SnakeGame | public int getSnakeLength()
    public static class SnakeGame {
        private int width;
        private int height;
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
            return body.peekFirst();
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
                return;
            }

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

            // Check if new head is on the food
            if (newHead.equals(food)) {
                score++;
                food = null; // Eat the food
            } else {
                body.pollLast(); // Remove tail if no food eaten
            }

            body.addFirst(newHead); // Add new head position
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            if (body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Food cannot be placed on the snake's body");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }
}