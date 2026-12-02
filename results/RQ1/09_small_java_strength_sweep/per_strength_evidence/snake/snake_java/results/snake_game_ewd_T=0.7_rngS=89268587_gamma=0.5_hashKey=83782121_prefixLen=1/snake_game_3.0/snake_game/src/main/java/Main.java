import java.util.ArrayDeque;
import java.util.Deque;

class Main {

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
            return 31 * x + y;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class SnakeGame {
        private final int width;
        private final int height;
        private Deque<Point> body;
        private Direction direction;
        private Point food;
        private int score;
        private boolean gameOver;

        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            initializeGame();
        }

        public void reset() {
            initializeGame();
        }

        public Point getHeadPosition() {
            return !body.isEmpty() ? body.peekFirst() : null;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (isOpposite(this.direction, direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = getNewHeadPosition(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (newHead.equals(food)) { // Consume food
                score++;
                body.addFirst(newHead);
            } else { // Normal move
                body.addFirst(newHead);
                body.removeLast();
            }

            if (newHead.equals(food)) {
                food = null; // Clear food after consumption
            }
        }

        public void setFoodPosition(int x, int y) {
            if (isWithinBounds(x, y) && !body.contains(new Point(x, y))) {
                this.food = new Point(x, y);
            } else {
                throw new IllegalArgumentException("Invalid food position");
            }
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void initializeGame() {
            body = new ArrayDeque<>();
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;

            int startX = width / 2;
            int startY = height / 2;
            body.addFirst(new Point(startX, startY));
            body.addFirst(new Point(startX - 1, startY));
        }

        private Point getNewHeadPosition(Point head) {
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

        private boolean isCollision(Point point) {
            return !isWithinBounds(point.x, point.y) || body.contains(point);
        }

        private boolean isWithinBounds(int x, int y) {
            return x >= 0 && x < width && y >= 0 && y < height;
        }

        private boolean isOpposite(Direction a, Direction b) {
            return (a == Direction.UP && b == Direction.DOWN) ||
                   (a == Direction.DOWN && b == Direction.UP) ||
                   (a == Direction.LEFT && b == Direction.RIGHT) ||
                   (a == Direction.RIGHT && b == Direction.LEFT);
        }
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT);
        game.move();
        game.setFoodPosition(3, 2);
        game.move();
        game.move();
    }
}