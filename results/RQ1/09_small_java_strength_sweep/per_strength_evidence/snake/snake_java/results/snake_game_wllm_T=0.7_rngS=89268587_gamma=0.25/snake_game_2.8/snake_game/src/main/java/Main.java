
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame snakeGame = new SnakeGame(5, 5);
        // Perform a few deterministic moves
        snakeGame.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        snakeGame.move();
        // No further action needed as per the requirement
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
            reset();
        }

        public void reset() {
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
            this.body.clear();
            int cx = width / 2;
            int cy = height / 2;
            this.body.addFirst(new Point(cx, cy));
            this.body.addFirst(new Point(cx - 1, cy));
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

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = new Point(0, 0);

            switch (direction) {
                case UP:
                    newHead = new Point(head.x, head.y - 1);
                    break;
                case DOWN:
                    newHead = new Point(head.x, head.y + 1);
                    break;
                case LEFT:
                    newHead = new Point(head.x - 1, head.y);
                    break;
                case RIGHT:
                    newHead = new Point(head.x + 1, head.y);
                    break;
            }

            if (isOutOfBound(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (isFoodPosition(newHead)) {
                score++;
                body.addFirst(newHead);
                food = null;
            } else {
                body.addFirst(newHead);
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position occupied by snake");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean isOpposite(Direction dir1, Direction dir2) {
            switch (dir1) {
                case UP:
                    return dir2 == Direction.DOWN;
                case DOWN:
                    return dir2 == Direction.UP;
                case LEFT:
                    return dir2 == Direction.RIGHT;
                case RIGHT:
                    return dir2 == Direction.LEFT;
            }
            return false;
        }

        private boolean isOutOfBound(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point segment : body) {
                if (segment.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isFoodPosition(Point point) {
            return food != null && food.equals(point);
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

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}