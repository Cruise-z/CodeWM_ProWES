import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        snakeGame.move();
        // Demonstration complete, return normally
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
            initializeSnakeBody();
        }

        private void initializeSnakeBody() {
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addLast(new Point(cx - 1, cy));
        }

        public void reset() {
            body.clear();
            initializeSnakeBody();
            direction = Direction.RIGHT;
            score = 0;
            food = null;
            gameOver = false;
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
            if (isOppositeDirection(this.direction, direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOppositeDirection(Direction current, Direction next) {
            return (current == Direction.UP && next == Direction.DOWN) ||
                   (current == Direction.DOWN && next == Direction.UP) ||
                   (current == Direction.LEFT && next == Direction.RIGHT) ||
                   (current == Direction.RIGHT && next == Direction.LEFT);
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

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
            }
        }

        private Point getNewHeadPosition(Point head) {
            int nx = head.x;
            int ny = head.y;

            switch (direction) {
                case UP:
                    ny -= 1;
                    break;
                case DOWN:
                    ny += 1;
                    break;
                case LEFT:
                    nx -= 1;
                    break;
                case RIGHT:
                    nx += 1;
                    break;
            }

            return new Point(nx, ny);
        }

        private boolean isCollision(Point newHead) {
            return isOutOfBound(newHead) || isSelfCollision(newHead);
        }

        private boolean isOutOfBound(Point point) {
            return point.x < 0 || point.y < 0 || point.x >= width || point.y >= height;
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
            Point newFoodPosition = new Point(x, y);

            if (isOutOfBounds(newFoodPosition) || isSnakeSegment(newFoodPosition)) {
                throw new IllegalArgumentException("Invalid food position");
            }

            food = newFoodPosition;
        }

        private boolean isOutOfBounds(Point point) {
            return point.x < 0 || point.y < 0 || point.x >= width || point.y >= height;
        }

        private boolean isSnakeSegment(Point point) {
            return body.contains(point);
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