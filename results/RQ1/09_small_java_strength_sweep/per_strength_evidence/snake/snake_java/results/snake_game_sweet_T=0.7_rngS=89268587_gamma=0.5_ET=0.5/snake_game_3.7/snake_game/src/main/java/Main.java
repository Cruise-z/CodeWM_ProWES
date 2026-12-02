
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
            if (this.direction != Direction.opposite(direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = body.peekFirst();
            Point nextHead = null;

            switch (direction) {
                case UP:
                    nextHead = new Point(head.x, head.y - 1);
                    break;
                case DOWN:
                    nextHead = new Point(head.x, head.y + 1);
                    break;
                case LEFT:
                    nextHead = new Point(head.x - 1, head.y);
                    break;
                case RIGHT:
                    nextHead = new Point(head.x + 1, head.y);
                    break;
            }

            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
            }
        }

        private boolean isCollision(Point head) {
            if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
                return true; // Wall collision
            }
            for (Point bodyPart : body) {
                if (head.equals(bodyPart)) {
                    return true; // Self collision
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
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;

        public static Direction opposite(Direction dir) {
            switch (dir) {
                case UP:
                    return DOWN;
                case DOWN:
                    return UP;
                case LEFT:
                    return RIGHT;
                case RIGHT:
                    return LEFT;
            }
            return null; // This line should never be reached
        }
    }
}