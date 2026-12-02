
import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        // Creating a small demo SnakeGame
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        // Performing some deterministic moves
        snakeGame.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        snakeGame.move();
        
        // Print the state (for demo purposes, this should be removed in production tests)
        System.out.println("Head Position: " + snakeGame.getHeadPosition());
        System.out.println("Score: " + snakeGame.getScore());
        System.out.println("Game Over: " + snakeGame.isGameOver());
        
        // Additional moves for demonstration
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        
        // Print the state (for demo purposes, this should be removed in production tests)
        System.out.println("After Food Consumption:");
        System.out.println("Head Position: " + snakeGame.getHeadPosition());
        System.out.println("Score: " + snakeGame.getScore());
        System.out.println("Snake Length: " + snakeGame.getSnakeLength());
        System.out.println("Game Over: " + snakeGame.isGameOver());
        
        // Resetting the game
        snakeGame.reset();
        
        // Print the state (for demo purposes, this should be removed in production tests)
        System.out.println("After Reset:");
        System.out.println("Head Position: " + snakeGame.getHeadPosition());
        System.out.println("Score: " + snakeGame.getScore());
        System.out.println("Snake Length: " + snakeGame.getSnakeLength());
        System.out.println("Game Over: " + snakeGame.isGameOver());
    }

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
            init();
        }

        public void reset() {
            init();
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

        public void changeDirection(Direction newDirection) {
            if (oppositeDirection(newDirection, this.direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = newDirection;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = nextHeadPosition(head);

            if (isCollision(newHead)) {
                gameOver = true;
            } else if (isFood(newHead)) {
                consumeFood(newHead);
            } else {
                normalMove(newHead);
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position: out of bounds");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Invalid food position: on snake body");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        // Initialization and internal state manipulation methods
        private void init() {
            int cx = width / 2;
            int cy = height / 2;
            body = new LinkedList<>();
            body.addFirst(new Point(cx, cy));
            body.addLast(new Point(cx - 1, cy));
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
            food = null;
        }

        private boolean isCollision(Point head) {
            return isOutOfBounds(head) || isSelfCollision(head);
        }

        private boolean isOutOfBounds(Point head) {
            return head.getX() < 0 || head.getX() >= width || head.getY() < 0 || head.getY() >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point segment : body) {
                if (segment.equals(head)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isFood(Point head) {
            return head.equals(food);
        }

        private void consumeFood(Point head) {
            score += 1;
            body.addFirst(head);
            food = null;
        }

        private void normalMove(Point head) {
            body.addFirst(head);
            body.pollLast();
        }

        private Point nextHeadPosition(Point head) {
            switch (direction) {
                case RIGHT:
                    return new Point(head.getX() + 1, head.getY());
                case LEFT:
                    return new Point(head.getX() - 1, head.getY());
                case UP:
                    return new Point(head.getX(), head.getY() - 1);
                case DOWN:
                default:
                    return new Point(head.getX(), head.getY() + 1);
            }
        }

        private boolean oppositeDirection(Direction dir1, Direction dir2) {
            switch (dir1) {
                case RIGHT:
                    return dir2 == Direction.LEFT;
                case LEFT:
                    return dir2 == Direction.RIGHT;
                case UP:
                    return dir2 == Direction.DOWN;
                case DOWN:
                default:
                    return dir2 == Direction.UP;
            }
        }
    }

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
            int result = x;
            result = 31 * result + y;
            return result;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}