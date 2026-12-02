import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Demonstrate the basic functionality with one move
        System.out.println("Head position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Game Over: " + game.isGameOver());
        System.out.println("Snake length: " + game.getSnakeLength());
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
            body.addFirst(new Point(cx, cy)); // Head
            body.addLast(new Point(cx - 1, cy)); // Tail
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
            if (!isImmediateReversal(this.direction, direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = getNextHeadPosition(head, this.direction);

            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (food != null && newHead.equals(food)) {
                score++;
                body.addFirst(newHead); // Eat food and grow
                food = null; // Clear food
            } else {
                body.addFirst(newHead); // Move head
                body.removeLast(); // Remove tail
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean isImmediateReversal(Direction current, Direction next) {
            return (current == Direction.UP && next == Direction.DOWN) ||
                   (current == Direction.DOWN && next == Direction.UP) ||
                   (current == Direction.LEFT && next == Direction.RIGHT) ||
                   (current == Direction.RIGHT && next == Direction.LEFT);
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
            }

            return new Point(newX, newY);
        }

        private boolean isWallCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            return body.contains(point) && !body.peekFirst().equals(point);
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
            return "(" + x + "," + y + ")";
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}