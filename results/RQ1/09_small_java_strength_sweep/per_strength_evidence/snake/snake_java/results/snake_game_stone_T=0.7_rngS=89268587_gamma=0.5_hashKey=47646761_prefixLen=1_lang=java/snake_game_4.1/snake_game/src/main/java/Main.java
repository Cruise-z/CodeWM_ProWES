import java.util.Deque;
import java.util.ArrayDeque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT);  // no-op since default RIGHT
        game.move();
        game.changeDirection(Direction.UP);    // change to UP
        game.move();
        game.changeDirection(Direction.DOWN);  // change to DOWN
        game.move();
        game.changeDirection(Direction.RIGHT);  // change to RIGHT
        game.setFoodPosition(4, 2);
        game.move();
        game.move();
        game.reset();
        game.changeDirection(Direction.RIGHT);  // no-op since default RIGHT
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

        private void initializeGame() {
            int cx = width / 2;
            int cy = height / 2;
            this.body = new ArrayDeque<>();
            this.body.add(new Point(cx, cy));
            this.body.add(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            initializeGame();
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
            if (this.direction == Direction.OPPOSITE.get(direction)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point currentHead = getHeadPosition();
            Point newHead = getNextHeadPosition(currentHead);

            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (food != null && newHead.equals(food)) {
                score++;
                body.addFirst(newHead);
                food = null;
            } else {
                body.removeLast();
                body.addFirst(newHead);
            }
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
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private boolean isWallCollision(Point head) {
            return head.x < 0 || head.y < 0 || head.x >= width || head.y >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point segment : body) {
                if (segment.equals(head) && !segment.equals(getTail())) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || isBodySegment(x, y)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = new Point(x, y);
        }

        private boolean isBodySegment(int x, int y) {
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    return true;
                }
            }
            return false;
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point getTail() {
            return body.peekLast();
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;

        public static Direction OPPOSITE(Direction direction) {
            switch (direction) {
                case UP:
                    return DOWN;
                case DOWN:
                    return UP;
                case LEFT:
                    return RIGHT;
                case RIGHT:
                    return LEFT;
                default:
                    throw new IllegalArgumentException("Invalid direction");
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
}