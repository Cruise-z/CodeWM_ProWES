
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move(); // Advance, check collisions, update body/score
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
            reset();
        }

        public void reset() {
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
            body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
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
            if (this.direction != opposite(direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = nextPosition(head);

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

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point nextPosition(Point current) {
            switch (direction) {
                case UP:
                    return new Point(current.x, current.y - 1);
                case DOWN:
                    return new Point(current.x, current.y + 1);
                case LEFT:
                    return new Point(current.x - 1, current.y);
                case RIGHT:
                    return new Point(current.x + 1, current.y);
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isCollision(Point newHead) {
            return isWallCollision(newHead) || isSelfCollision(newHead);
        }

        private boolean isWallCollision(Point newHead) {
            return newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height;
        }

        private boolean isSelfCollision(Point newHead) {
            return body.contains(newHead);
        }

        private Direction opposite(Direction direction) {
            switch (direction) {
                case UP:
                    return Direction.DOWN;
                case DOWN:
                    return Direction.UP;
                case LEFT:
                    return Direction.RIGHT;
                case RIGHT:
                    return Direction.LEFT;
                default:
                    throw new IllegalStateException("Unknown direction");
            }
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

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}