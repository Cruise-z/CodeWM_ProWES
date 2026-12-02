
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        // Entry point: creates a small demo SnakeGame, performs a few deterministic moves, and returns normally without external IO, GUI, or System.exit.
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Demonstration completes; game returns to initial state.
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
            body = new ArrayDeque<>();
            body.addFirst(new Point(width / 2, height / 2));
            body.addFirst(new Point(width / 2 - 1, height / 2));
            score = 0;
            gameOver = false;
            food = null;
            direction = Direction.RIGHT;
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
            if (isOpposite(direction, this.direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        private boolean isOpposite(Direction a, Direction b) {
            switch (a) {
                case UP: return b == Direction.DOWN;
                case DOWN: return b == Direction.UP;
                case LEFT: return b == Direction.RIGHT;
                case RIGHT: return b == Direction.LEFT;
                default: return false;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = getNextPosition(head, direction);
            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }
            if (nextHead.equals(food)) {
                score++;
                eatFood();
            } else {
                body.pollLast();
            }
            body.addFirst(nextHead);
        }

        private Point getNextPosition(Point head, Direction direction) {
            switch (direction) {
                case UP: return new Point(head.x, head.y - 1);
                case DOWN: return new Point(head.x, head.y + 1);
                case LEFT: return new Point(head.x - 1, head.y);
                case RIGHT: return new Point(head.x + 1, head.y);
                default: return head; // Should never happen
            }
        }

        private boolean isCollision(Point head) {
            return isOutOfBounds(head) || isSelfCollision(head);
        }

        private boolean isOutOfBounds(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(head)) {
                    return true;
                }
            }
            return false;
        }

        private void eatFood() {
            food = null;
            score++; // Already incremented in move(), this ensures score stays correct
        }

        public void setFoodPosition(int x, int y) {
            Point potentialFood = new Point(x, y);
            if (!isWithinBounds(potentialFood) || isOccupiedBySnake(potentialFood)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = potentialFood;
        }

        private boolean isWithinBounds(Point point) {
            return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
        }

        private boolean isOccupiedBySnake(Point point) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(point)) {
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

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}