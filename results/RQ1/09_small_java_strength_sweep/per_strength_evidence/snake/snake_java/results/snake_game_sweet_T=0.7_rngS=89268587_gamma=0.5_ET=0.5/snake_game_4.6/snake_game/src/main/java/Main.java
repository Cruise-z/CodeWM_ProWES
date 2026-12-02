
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
            initGame();
        }

        private void initGame() {
            body = new ArrayDeque<>();
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
            food = null;
        }

        public void reset() {
            initGame();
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
            if (oppositeDirection(this.direction, direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        private boolean oppositeDirection(Direction d1, Direction d2) {
            return (d1 == Direction.UP && d2 == Direction.DOWN) ||
                   (d1 == Direction.DOWN && d2 == Direction.UP) ||
                   (d1 == Direction.LEFT && d2 == Direction.RIGHT) ||
                   (d1 == Direction.RIGHT && d2 == Direction.LEFT);
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = nextHeadPosition(head);
            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }
            body.addFirst(nextHead);
            if (nextHead.equals(food)) {
                score++;
                food = null; // Food consumed
            } else {
                body.removeLast(); // Move tail
            }
        }

        private Point nextHeadPosition(Point head) {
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
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private boolean isCollision(Point head) {
            return isWallCollision(head) || isSelfCollision(head);
        }

        private boolean isWallCollision(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(head)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            Point potentialFood = new Point(x, y);
            for (Point bodyPart : body) {
                if (bodyPart.equals(potentialFood)) {
                    throw new IllegalArgumentException("Food position occupied by snake");
                }
            }
            food = potentialFood;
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

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}