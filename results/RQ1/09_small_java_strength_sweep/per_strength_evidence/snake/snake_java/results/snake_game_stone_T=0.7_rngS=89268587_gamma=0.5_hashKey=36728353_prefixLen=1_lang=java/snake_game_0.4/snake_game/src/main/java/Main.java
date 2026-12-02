import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Demonstration ends here, returning normally without side effects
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
            direction = Direction.RIGHT;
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextHeadPosition(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null; // Food consumed
            } else {
                body.removeLast(); // Remove tail if not growing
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

        private boolean isCollision(Point newHead) {
            return isWallCollision(newHead) || isSelfCollision(newHead);
        }

        private boolean isWallCollision(Point newHead) {
            return newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height;
        }

        private boolean isSelfCollision(Point newHead) {
            for (Point segment : body) {
                if (segment.equals(newHead)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Food position is occupied by snake body");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public static enum Direction {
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
}