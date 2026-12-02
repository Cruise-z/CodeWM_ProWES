
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Entry point: creates a small demo SnakeGame, performs a few deterministic moves, and returns normally without external IO, GUI, or System.exit.
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Demonstration completes here, leaving no persistent global state.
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
            score = 0;
            gameOver = false;
            food = null;
            body = new ArrayDeque<>();
            direction = Direction.RIGHT;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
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
            if (direction == getOppositeDirection(this.direction)) {
                return;
            }
            this.direction = direction;
        }

        private Direction getOppositeDirection(Direction dir) {
            switch (dir) {
                case UP:
                    return Direction.DOWN;
                case DOWN:
                    return Direction.UP;
                case LEFT:
                    return Direction.RIGHT;
                case RIGHT:
                    return Direction.LEFT;
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition(head);

            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }

            if (nextHead.equals(food)) {
                eatFood(nextHead);
            } else {
                moveBody(nextHead);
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
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isCollision(Point head) {
            return isWallCollision(head) || isSelfCollision(head);
        }

        private boolean isWallCollision(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point segment : body) {
                if (segment.equals(head)) {
                    return true;
                }
            }
            return false;
        }

        private void eatFood(Point head) {
            score++;
            body.addFirst(head);
            food = null; // Food is consumed
        }

        private void moveBody(Point head) {
            body.addFirst(head);
            body.removeLast();
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Food position occupied by snake");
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
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}