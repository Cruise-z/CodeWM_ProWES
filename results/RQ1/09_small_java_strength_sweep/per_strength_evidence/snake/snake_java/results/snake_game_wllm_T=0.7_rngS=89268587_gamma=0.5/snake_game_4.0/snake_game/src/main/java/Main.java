
import java.util.ArrayDeque;
import java.util.Deque;

class Main {
    public static void main(String[] args) {
        // Entry point demo
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        game.move();
        // No further action needed for deterministic demo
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
            score = 0;
            gameOver = false;
            body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
            direction = Direction.RIGHT;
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
            return (direction == Direction.UP && newDirection == Direction.DOWN) ||
                   (direction == Direction.DOWN && newDirection == Direction.UP) ||
                   (direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
                   (direction == Direction.RIGHT && newDirection == Direction.LEFT);
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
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
                food = null; // Food consumed
            } else {
                body.removeLast();
            }
        }

        private boolean isCollision(Point head) {
            return isOutOfBounds(head) || body.contains(head);
        }

        private boolean isOutOfBounds(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            Point potentialFood = new Point(x, y);
            if (body.contains(potentialFood)) {
                throw new IllegalArgumentException("Food position occupied by snake");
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

            if (!equals(this)) {
                throw new IllegalArgumentException("Invalid Point coordinates");
            }
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point)) return false;
            Point point = (Point) o;
            return x == point.x &&
                   y == point.y;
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