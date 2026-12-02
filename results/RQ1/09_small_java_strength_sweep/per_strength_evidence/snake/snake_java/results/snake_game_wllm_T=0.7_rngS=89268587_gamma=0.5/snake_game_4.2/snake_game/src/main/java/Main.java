
import java.util.ArrayDeque;
import java.util.Deque;

class Main {
    public static void main(String[] args) {
        // Entry point demo with deterministic moves
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        game.move();
        // Additional deterministic moves can be added here for a more complete demo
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
            if (isOpposite(direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOpposite(Direction newDirection) {
            return this.direction == Direction.UP && newDirection == Direction.DOWN ||
                   this.direction == Direction.DOWN && newDirection == Direction.UP ||
                   this.direction == Direction.LEFT && newDirection == Direction.RIGHT ||
                   this.direction == Direction.RIGHT && newDirection == Direction.LEFT;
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
            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.pollLast();
            }
        }

        private boolean isCollision(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height || body.contains(head);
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
                    return head; // This should never happen
            }
        }

        public void setFoodPosition(int x, int y) {
            Point potentialFoodPosition = new Point(x, y);
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(potentialFoodPosition)) {
                throw new IllegalArgumentException("Invalid food position: (" + x + ", " + y + ")");
            }
            food = potentialFoodPosition;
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
            return Objects.hash(x, y);
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}