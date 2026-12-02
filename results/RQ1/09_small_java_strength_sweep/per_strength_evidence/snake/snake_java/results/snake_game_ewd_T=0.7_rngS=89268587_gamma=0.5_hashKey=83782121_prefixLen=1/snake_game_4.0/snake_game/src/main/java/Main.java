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
            body = new ArrayDeque<>();
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            initializeSnake();
        }

        public void reset() {
            body.clear();
            direction = DEFAULT_DIRECTION;
            score = 0;
            gameOver = false;
            food = null;
            initializeSnake();
        }

        public Point getHeadPosition() {
            return !body.isEmpty() ? body.peekLast() : null;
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

            Point head = body.peekLast();
            Point newHead = getNewHeadPosition(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (newHead.equals(food)) { // Consume food
                body.addLast(newHead);
                score++;
                food = null; // Clear food after consumption
            } else { // Normal move
                body.addLast(newHead);
                body.pollFirst(); // Shift body by removing tail
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || y < 0 || x >= width || y >= height || body.contains(new Point(x, y))) {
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

        private Point getNewHeadPosition(Point currentHead) {
            switch (direction) {
                case UP:
                    return new Point(currentHead.x, currentHead.y - 1);
                case DOWN:
                    return new Point(currentHead.x, currentHead.y + 1);
                case LEFT:
                    return new Point(currentHead.x - 1, currentHead.y);
                case RIGHT:
                    return new Point(currentHead.x + 1, currentHead.y);
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isCollision(Point point) {
            if (point.x < 0 || point.y < 0 || point.x >= width || point.y >= height) {
                return true; // Wall collision
            }
            if (body.contains(point)) {
                return true; // Self-collision
            }
            return false;
        }

        private boolean isOpposite(Direction a, Direction b) {
            if (a == null || b == null) {
                return false;
            }
            return (a == Direction.UP && b == Direction.DOWN) ||
                   (a == Direction.DOWN && b == Direction.UP) ||
                   (a == Direction.LEFT && b == Direction.RIGHT) ||
                   (a == Direction.RIGHT && b == Direction.LEFT);
        }
    }

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move();
        snakeGame.changeDirection(Direction.UP); // Should be ignored
        snakeGame.move();
        snakeGame.move();
        snakeGame.setFoodPosition(3, 1);
        snakeGame.setFoodPosition(3, 0); // Should be eaten
        snakeGame.move();
        snakeGame.setFoodPosition(2, 0); // Should be eaten
        snakeGame.setFoodPosition(1, 0); // Should be eaten
        snakeGame.setFoodPosition(0, 0); // Should be eaten
        snakeGame.setFoodPosition(1, 1);
        snakeGame.setFoodPosition(2, 1);
    }
}