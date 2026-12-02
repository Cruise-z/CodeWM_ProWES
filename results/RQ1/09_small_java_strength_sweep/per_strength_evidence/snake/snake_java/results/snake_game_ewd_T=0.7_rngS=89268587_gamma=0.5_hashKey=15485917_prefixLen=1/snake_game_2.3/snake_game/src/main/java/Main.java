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
        System.out.println("Snake length: " + game.getSnakeLength());

        // Reset the game
        game.reset();
        System.out.println("After reset:");
        System.out.println("Head position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Game Over: " + game.isGameOver());
        System.out.println("Snake length: " + game.getSnakeLength());

        // Place food and demonstrate consumption
        game.setFoodPosition(3, 2);
        game.move();
        System.out.println("After consuming food:");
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
            reset();
        }

        public void reset() {
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));  // head
            body.addLast(new Point(cx - 1, cy)); // tail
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
            if (!this.direction.isOpposite(direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition(head, this.direction);

            if (isWallCollision(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                food = null; // Consume food
            } else {
                body.removeLast(); // Move tail
            }
        }

        private Point getNextHeadPosition(Point currentHead, Direction direction) {
            switch (direction) {
                case UP:
                    return new Point(currentHead.x, currentHead.y - 1);
                case DOWN:
                    return new Point(currentHead.x, currentHead.y + 1);
                case LEFT:
                    return new Point(currentHead.x - 1, currentHead.y);
                case RIGHT:
                    return new Point(currentHead.x + 1, currentHead.y);
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isWallCollision(Point point) {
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
            if (isBodyOccupied(x, y)) {
                throw new IllegalArgumentException("Food position occupied by snake body");
            }
            food = new Point(x, y);
        }

        private boolean isBodyOccupied(int x, int y) {
            for (Point bodyPart : body) {
                if (bodyPart.x == x && bodyPart.y == y) {
                    return true;
                }
            }
            return false;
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
            if (!(o instanceof Point)) return false;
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

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;

        public boolean isOpposite(Direction other) {
            switch (this) {
                case UP:
                    return other == DOWN;
                case DOWN:
                    return other == UP;
                case LEFT:
                    return other == RIGHT;
                case RIGHT:
                    return other == LEFT;
                default:
                    return false;
            }
        }
    }
}