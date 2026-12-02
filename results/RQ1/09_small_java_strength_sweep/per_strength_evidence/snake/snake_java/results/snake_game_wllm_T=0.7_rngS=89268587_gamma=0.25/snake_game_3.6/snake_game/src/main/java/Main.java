
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame snakeGame = new SnakeGame(5, 5);
        // Perform a few deterministic moves
        snakeGame.changeDirection(Direction.RIGHT); // No-op, already right
        snakeGame.move();
        // No external IO or System.exit
    }

    public static class SnakeGame {
        private static final int INITIAL_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;
        private static final int INITIAL_SCORE = 0;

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
            init();
        }

        private void init() {
            int midX = width / 2;
            int midY = height / 2;
            body = new ArrayDeque<>();
            body.addFirst(new Point(midX, midY));
            body.addLast(new Point(midX - 1, midY));
            this.direction = DEFAULT_DIRECTION;
            this.score = INITIAL_SCORE;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            init();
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
            if (isOpposite(this.direction, direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOpposite(Direction dir1, Direction dir2) {
            switch (dir1) {
                case UP:
                    return dir2 == Direction.DOWN;
                case DOWN:
                    return dir2 == Direction.UP;
                case LEFT:
                    return dir2 == Direction.RIGHT;
                case RIGHT:
                    return dir2 == Direction.LEFT;
            }
            return false;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = nextHeadPosition(head);

            if (isCollision(nextHead)) {
                gameOver = true;
            } else if (isFood(nextHead)) {
                consumeFood(nextHead);
            } else {
                normalMove(nextHead);
            }
        }

        private Point nextHeadPosition(Point head) {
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

        private boolean isCollision(Point head) {
            return isOutOfBounds(head) || isSelfCollision(head);
        }

        private boolean isOutOfBounds(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point segment : body) {
                if (segment.equals(head)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isFood(Point head) {
            return food != null && food.equals(head);
        }

        private void consumeFood(Point head) {
            score += 1;
            body.addFirst(head);
            food = null;
        }

        private void normalMove(Point head) {
            body.addFirst(head);
            body.pollLast();
        }

        public void setFoodPosition(int x, int y) {
            Point candidateFoodPosition = new Point(x, y);
            if (!isInBounds(candidateFoodPosition) || isOccupiedBySnake(candidateFoodPosition)) {
                throw new IllegalArgumentException("Invalid food position: out of bounds or occupied");
            }
            this.food = candidateFoodPosition;
        }

        private boolean isInBounds(Point point) {
            return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
        }

        private boolean isOccupiedBySnake(Point point) {
            for (Point segment : body) {
                if (segment.equals(point)) {
                    return true;
                }
            }
            return false;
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