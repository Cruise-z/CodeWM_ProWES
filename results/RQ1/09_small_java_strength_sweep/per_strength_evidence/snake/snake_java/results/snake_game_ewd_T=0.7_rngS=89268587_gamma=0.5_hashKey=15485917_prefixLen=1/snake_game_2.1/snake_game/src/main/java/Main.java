import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Demonstrate a simple deterministic move
        System.out.println("Head position after move: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Game Over: " + game.isGameOver());
        System.out.println("Snake Length: " + game.getSnakeLength());

        // Reset the game
        game.reset();
        System.out.println("After reset:");
        System.out.println("Head position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Game Over: " + game.isGameOver());
        System.out.println("Snake Length: " + game.getSnakeLength());

        // Place food and demonstrate consumption
        game.setFoodPosition(3, 2);
        game.move();
        System.out.println("After consuming food:");
        System.out.println("Head position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Game Over: " + game.isGameOver());
        System.out.println("Snake Length: " + game.getSnakeLength());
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
            initializeSnake();
        }

        private void initializeSnake() {
            int cx = width / 2;
            int cy = height / 2;
            body.clear();
            body.addFirst(new Point(cx, cy)); // Head
            body.addLast(new Point(cx - 1, cy)); // Tail
        }

        public void reset() {
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
            initializeSnake();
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
            if (isOpposite(this.direction, direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOpposite(Direction current, Direction newDirection) {
            return (current == Direction.UP && newDirection == Direction.DOWN) ||
                   (current == Direction.DOWN && newDirection == Direction.UP) ||
                   (current == Direction.LEFT && newDirection == Direction.RIGHT) ||
                   (current == Direction.RIGHT && newDirection == Direction.LEFT);
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition(head);

            if (isOutOfBound(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                food = null; // Clear food
            } else {
                body.removeLast(); // Move tail
            }
        }

        private Point getNextHeadPosition(Point head) {
            switch (direction) {
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case RIGHT:
                    return new Point(head.x + 1, head.y);
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isOutOfBound(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point bodyPart : body) {
                if (bodyPart.x == x && bodyPart.y == y) {
                    throw new IllegalArgumentException("Food position cannot be on the snake's body");
                }
            }
            food = new Point(x, y);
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
            return "(" + x + "," + y + ")";
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}