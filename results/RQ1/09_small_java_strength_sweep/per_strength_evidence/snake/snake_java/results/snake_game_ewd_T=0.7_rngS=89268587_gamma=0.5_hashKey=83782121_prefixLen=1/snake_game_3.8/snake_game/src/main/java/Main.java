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
            return Objects.hash(x, y);
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class SnakeGame {
        private final int width;
        private final int height;
        private final Deque<Point> body;
        private Direction direction;
        private Point food;
        private int score;
        private boolean gameOver;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;
        private static final int DEFAULT_INITIAL_LENGTH = 2;

        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            this.body = new ArrayDeque<>();
            initializeSnake();
            this.direction = DEFAULT_DIRECTION;
            this.score = 0;
            this.gameOver = false;
            // No food placed initially
        }

        public void reset() {
            body.clear();
            initializeSnake();
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            food = null; // Clear food (no food until setFoodPosition is called)
        }

        public Point getHeadPosition() {
            return body.peek();
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (!canChangeTo(direction)) return;
            this.direction = direction;
        }

        public void move() {
            if (gameOver) return;

            Point head = body.peek();
            Point newHead = nextPosition(head);

            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (newHead.equals(food)) { // Consume food
                score++;
                body.addFirst(newHead);
            } else { // Shift body
                body.addFirst(newHead);
                body.removeLast();
            }
            food = null; // Clear food after consumption
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void initializeSnake() {
            int startX = width / 2;
            int startY = height / 2;
            body.add(new Point(startX, startY));
            body.add(new Point(startX - 1, startY));
        }

        private Point nextPosition(Point current) {
            int newX = current.x;
            int newY = current.y;
            switch (direction) {
                case UP:
                    newY--;
                    break;
                case DOWN:
                    newY++;
                    break;
                case LEFT:
                    newX--;
                    break;
                case RIGHT:
                    newX++;
                    break;
            }
            return new Point(newX, newY);
        }

        private boolean canChangeTo(Direction direction) {
            return !opposites(this.direction, direction);
        }

        private boolean opposites(Direction a, Direction b) {
            return (a == Direction.UP && b == Direction.DOWN) ||
                   (a == Direction.DOWN && b == Direction.UP) ||
                   (a == Direction.LEFT && b == Direction.RIGHT) ||
                   (a == Direction.RIGHT && b == Direction.LEFT);
        }

        private boolean isWallCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            return body.stream().anyMatch(bodyPart -> bodyPart.x == point.x && bodyPart.y == point.y);
        }
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        game.move();
        // Additional moves and tests can be performed here
    }
}