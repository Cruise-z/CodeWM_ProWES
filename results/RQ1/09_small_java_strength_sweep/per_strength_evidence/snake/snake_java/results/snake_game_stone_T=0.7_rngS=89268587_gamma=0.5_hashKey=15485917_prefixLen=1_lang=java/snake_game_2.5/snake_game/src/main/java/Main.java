import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Demonstrate a simple deterministic move and check state
        System.out.println("Head position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Game Over: " + game.isGameOver());
        System.out.println("Snake Length: " + game.getSnakeLength());

        // Additional demonstration
        game.setFoodPosition(3, 2);
        game.move();
        System.out.println("Head position after eating food: " + game.getHeadPosition());
        System.out.println("Score after eating food: " + game.getScore());
        System.out.println("Game Over after eating food: " + game.isGameOver());
        System.out.println("Snake Length after eating food: " + game.getSnakeLength());

        // Reset the game
        game.reset();
        System.out.println("After reset - Head position: " + game.getHeadPosition());
        System.out.println("After reset - Score: " + game.getScore());
        System.out.println("After reset - Game Over: " + game.isGameOver());
        System.out.println("After reset - Snake Length: " + game.getSnakeLength());
    }

    public static class SnakeGame {
        private final int width;
        private final int height;
        private final Deque<Point> body;
        private Direction direction;
        private Point food;
        private int score;
        private boolean gameOver;

        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            this.body = new ArrayDeque<>();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            reset();
        }

        public void reset() {
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // head
            body.addLast(new Point(cx - 1, cy)); // tail
            food = null;
            score = 0;
            gameOver = false;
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = getNextHeadPosition(head, direction);

            // Check for wall collision
            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                gameOver = true;
                return;
            }

            // Check for self collision
            if (body.contains(newHead)) {
                gameOver = true;
                return;
            }

            // Check for food consumption
            if (newHead.equals(food)) {
                score++;
                body.addFirst(newHead); // Keep tail, snake grows
                food = null; // Clear food
            } else {
                body.addFirst(newHead); // Move head
                body.removeLast(); // Remove tail
            }
        }

        private Point getNextHeadPosition(Point head, Direction direction) {
            int newX = head.x;
            int newY = head.y;
            switch (direction) {
                case UP:
                    newY--;
                    break;
                case DOWN:
                    newY++;
                    break;
                case LEFT:
                    newX--;
                    break;
                case RIGHT:
                    newX++;
                    break;
                default:
                    throw new IllegalStateException("Unexpected direction");
            }
            return new Point(newX, newY);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            Point potentialFood = new Point(x, y);
            if (body.contains(potentialFood)) {
                throw new IllegalArgumentException("Food position is occupied by snake body");
            }
            this.food = potentialFood;
        }

        public int getSnakeLength() {
            return body.size();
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
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }

        @Override
        public String toString() {
            return "Point{" +
                    "x=" + x +
                    ", y=" + y +
                    '}';
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}