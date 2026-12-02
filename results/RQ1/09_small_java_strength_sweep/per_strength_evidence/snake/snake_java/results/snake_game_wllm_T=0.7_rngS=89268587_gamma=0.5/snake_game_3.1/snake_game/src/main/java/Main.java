
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        // Entry point: creates a small demo SnakeGame, performs a few deterministic moves, and returns normally without external IO, GUI, or System.exit.
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Demonstration completes; game returns to caller normally without side effects.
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
            initGame();
        }

        private void initGame() {
            int cx = width / 2;
            int cy = height / 2;
            body.clear();
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.food = null;
            this.score = 0;
            this.gameOver = false;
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
            if (isOpposite(direction, this.direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOpposite(Direction d1, Direction d2) {
            if (d1 == Direction.UP && d2 == Direction.DOWN) return true;
            if (d1 == Direction.DOWN && d2 == Direction.UP) return true;
            if (d1 == Direction.LEFT && d2 == Direction.RIGHT) return true;
            if (d1 == Direction.RIGHT && d2 == Direction.LEFT) return true;
            return false;
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = getNextPosition(head, direction);
            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }
            if (nextHead.equals(food)) {
                eatFood();
            } else {
                shiftBody(nextHead);
            }
        }

        private Point getNextPosition(Point head, Direction direction) {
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
                    throw new IllegalArgumentException("Unknown direction");
            }
        }

        private boolean isCollision(Point head) {
            return isOutOfBounds(head) || body.contains(head);
        }

        private boolean isOutOfBounds(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private void eatFood() {
            score++;
            body.addFirst(food);
            food = null;
        }

        private void shiftBody(Point nextHead) {
            body.addFirst(nextHead);
            body.removeLast();
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            Point potentialFood = new Point(x, y);
            if (body.contains(potentialFood)) {
                throw new IllegalArgumentException("Food position occupied by snake");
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
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}