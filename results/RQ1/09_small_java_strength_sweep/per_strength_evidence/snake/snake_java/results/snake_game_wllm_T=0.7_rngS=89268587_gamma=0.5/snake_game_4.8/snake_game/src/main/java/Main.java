
import java.util.Deque;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        // Perform some predetermined moves to demonstrate functionality
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Additional demonstration moves can be added here if needed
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
            body = new LinkedList<>();
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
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
            if (isOpposite(direction, this.direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOpposite(Direction d1, Direction d2) {
            switch (d1) {
                case UP: return d2 == Direction.DOWN;
                case DOWN: return d2 == Direction.UP;
                case LEFT: return d2 == Direction.RIGHT;
                case RIGHT: return d2 == Direction.LEFT;
                default: return false;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point nextHead = calculateNextHead();
            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }
            body.addFirst(nextHead);
            if (nextHead.equals(food)) {
                score++;
            } else {
                body.pollLast();
            }
            if (nextHead.equals(food)) {
                food = null;
            }
        }

        private boolean isCollision(Point head) {
            return outOfBounds(head) || selfCollision(head);
        }

        private boolean outOfBounds(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean selfCollision(Point head) {
            for (Point segment : body) {
                if (head.equals(segment)) {
                    return true;
                }
            }
            return false;
        }

        private Point calculateNextHead() {
            Point head = getHeadPosition();
            switch (direction) {
                case UP: return new Point(head.x, head.y - 1);
                case DOWN: return new Point(head.x, head.y + 1);
                case LEFT: return new Point(head.x - 1, head.y);
                case RIGHT: return new Point(head.x + 1, head.y);
                default: return head; // This should never happen
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of grid bounds");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position occupied by snake");
                }
            }
            food = new Point(x, y);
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
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}