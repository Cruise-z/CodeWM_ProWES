
import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame snakeGame = new SnakeGame(5, 5);
        // Perform a few deterministic moves
        snakeGame.changeDirection(Direction.RIGHT); // No-op, already right
        snakeGame.move();
        // Additional deterministic moves for demonstration
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.move(); // Eat the food at (3,2)
        // Verify game state: score should be 1, snake length should be 3
        // No IO or side effects, return normally without modification of external global state
    }

    public static class SnakeGame {
        private static final int DEFAULT_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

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

        public void reset() {
            init();
        }

        private void init() {
            score = 0;
            gameOver = false;
            direction = DEFAULT_DIRECTION;
            body = new LinkedList<>();
            int midX = width / 2;
            int midY = height / 2;
            body.addFirst(new Point(midX, midY));
            body.addLast(new Point(midX - 1, midY));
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
            if (isOppositeDirection(direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOppositeDirection(Direction newDirection) {
            switch (this.direction) {
                case UP:
                    return newDirection == Direction.DOWN;
                case DOWN:
                    return newDirection == Direction.UP;
                case LEFT:
                    return newDirection == Direction.RIGHT;
                case RIGHT:
                    return newDirection == Direction.LEFT;
            }
            return false;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition(head);

            if (isCollision(nextHead)) {
                gameOver = true;
            } else if (isFoodPosition(nextHead)) {
                eatFood(nextHead);
            } else {
                normalMove(nextHead);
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

        private boolean isFoodPosition(Point head) {
            return head.equals(food);
        }

        private void eatFood(Point head) {
            score += 1;
            body.addFirst(head);
            food = null;
        }

        private void normalMove(Point head) {
            body.addFirst(head);
            body.pollLast();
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
            }
            throw new IllegalStateException("Invalid game state: undefined direction");
        }

        public void setFoodPosition(int x, int y) {
            Point candidateFoodPosition = new Point(x, y);
            if (!isInBounds(candidateFoodPosition) || isOccupiedBySnake(candidateFoodPosition)) {
                throw new IllegalArgumentException("Invalid food position: out of bounds or occupied");
            }
            food = candidateFoodPosition;
        }

        private boolean isInBounds(Point position) {
            return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
        }

        private boolean isOccupiedBySnake(Point position) {
            for (Point segment : body) {
                if (segment.equals(position)) {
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
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Point)) {
                return false;
            }
            Point other = (Point) obj;
            return this.x == other.x && this.y == other.y;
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