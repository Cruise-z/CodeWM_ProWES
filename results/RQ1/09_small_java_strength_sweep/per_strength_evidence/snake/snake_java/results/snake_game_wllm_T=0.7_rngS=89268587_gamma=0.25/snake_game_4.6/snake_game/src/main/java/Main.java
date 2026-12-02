
import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static class SnakeGame {
        private static final int INITIAL_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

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
            this.body = new LinkedList<>();
            init();
        }

        private void init() {
            score = 0;
            gameOver = false;
            direction = DEFAULT_DIRECTION;
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addLast(new Point(cx - 1, cy));
            food = null;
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
            if (!isOpposite(newDirection, direction)) {
                this.direction = newDirection;
            }
        }

        private boolean isOpposite(Direction dir1, Direction dir2) {
            switch (dir1) {
                case UP:    return dir2 == Direction.DOWN;
                case DOWN:  return dir2 == Direction.UP;
                case LEFT:  return dir2 == Direction.RIGHT;
                case RIGHT: return dir2 == Direction.LEFT;
            }
            return false;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = computeNextHead(head);

            if (isCollision(nextHead)) {
                gameOver = true;
            } else if (isFoodPosition(nextHead)) {
                // Consume food
                score++;
                // Grow by keeping the tail
            } else {
                // Shift body: add new head and remove tail
                body.pollLast();
            }

            body.addFirst(nextHead);
        }

        private Point computeNextHead(Point head) {
            switch (direction) {
                case UP:    return new Point(head.x, head.y - 1);
                case DOWN:  return new Point(head.x, head.y + 1);
                case LEFT:  return new Point(head.x - 1, head.y);
                case RIGHT: return new Point(head.x + 1, head.y);
            }
            return head;
        }

        private boolean isCollision(Point head) {
            return isOutOfBounds(head) || isSelfCollision(head);
        }

        private boolean isOutOfBounds(Point head) {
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

        private boolean isFoodPosition(Point head) {
            return head.equals(food);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position conflicts with snake's body");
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
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        // Thin demo for entry point testing
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT);
        snakeGame.move();
    }
}