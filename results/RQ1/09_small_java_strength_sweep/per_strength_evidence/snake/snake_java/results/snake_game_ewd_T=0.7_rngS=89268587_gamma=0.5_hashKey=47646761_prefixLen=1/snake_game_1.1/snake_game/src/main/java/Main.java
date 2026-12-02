
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame with a 5x5 grid
        SnakeGame game = new SnakeGame(5, 5);

        // Perform a few deterministic moves
        game.changeDirection(Direction.RIGHT);  // No-op since default direction is RIGHT
        game.move();
        game.changeDirection(Direction.UP);
        game.move();
        game.changeDirection(Direction.LEFT);
        game.move();
        game.changeDirection(Direction.DOWN);
        game.move();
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

            int cx = width / 2;
            int cy = height / 2;
            body.add(new Point(cx, cy));
            body.add(new Point(cx - 1, cy));
        }

        public void reset() {
            body.clear();
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;

            int cx = width / 2;
            int cy = height / 2;
            body.add(new Point(cx, cy));
            body.add(new Point(cx - 1, cy));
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
            if (this.direction == Direction.UP && direction == Direction.DOWN ||
                this.direction == Direction.DOWN && direction == Direction.UP ||
                this.direction == Direction.LEFT && direction == Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction == Direction.LEFT) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition(head);

            if (isWallCollision(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            if (nextHead.equals(food)) {
                score++;
                body.addFirst(nextHead);
                food = null;
            } else {
                body.addFirst(nextHead);
                body.removeLast();
            }
        }

        private Point getNextHeadPosition(Point head) {
            int x = head.x;
            int y = head.y;

            switch (direction) {
                case UP:
                    y--;
                    break;
                case DOWN:
                    y++;
                    break;
                case LEFT:
                    x--;
                    break;
                case RIGHT:
                    x++;
                    break;
            }

            return new Point(x, y);
        }

        private boolean isWallCollision(Point point) {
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

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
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
}