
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
            if (this.direction != getOppositeDirection(direction)) {
                this.direction = direction;
            }
        }

        private Direction getOppositeDirection(Direction direction) {
            switch (direction) {
                case UP:
                    return Direction.DOWN;
                case DOWN:
                    return Direction.UP;
                case LEFT:
                    return Direction.RIGHT;
                case RIGHT:
                    return Direction.LEFT;
            }
            throw new IllegalArgumentException("Invalid direction");
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextPosition(head, direction);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null; // Food consumed, clear it
            } else {
                body.pollLast(); // Remove tail if no food was consumed
            }
        }

        private Point getNextPosition(Point head, Direction direction) {
            switch (direction) {
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case RIGHT:
                    return new Point(head.x + 1, head.y);
            }
            throw new IllegalArgumentException("Invalid direction");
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