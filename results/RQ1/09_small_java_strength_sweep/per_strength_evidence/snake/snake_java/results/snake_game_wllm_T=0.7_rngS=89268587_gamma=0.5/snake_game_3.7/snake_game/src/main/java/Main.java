
import java.util.ArrayDeque;
import java.util.Deque;

class Main {
    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Additional deterministic moves can be added here for a small demo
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
            reset();
        }

        public void reset() {
            body.clear();
            body.addFirst(new Point(width / 2, height / 2));
            body.addFirst(new Point((width / 2) - 1, height / 2));
            food = null;
            score = 0;
            gameOver = false;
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
                return;
            }
            this.direction = direction;
        }

        private boolean isOpposite(Direction d1, Direction d2) {
            return (d1 == Direction.UP && d2 == Direction.DOWN) ||
                   (d1 == Direction.DOWN && d2 == Direction.UP) ||
                   (d1 == Direction.LEFT && d2 == Direction.RIGHT) ||
                   (d1 == Direction.RIGHT && d2 == Direction.LEFT);
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = body.peekFirst();
            Point nextHead = getNextHeadPosition(head);

            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                // Food is consumed, so we do not remove the tail
                placeNewFood();
            } else {
                // No food was consumed, so remove the tail
                body.pollLast();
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
                    throw new IllegalStateException("Unexpected direction");
            }
        }

        private boolean isCollision(Point head) {
            if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
                return true; // Wall collision
            }
            for (Point bodyPart : body) {
                if (bodyPart.equals(head)) {
                    return true; // Self collision
                }
            }
            return false;
        }

        private void placeNewFood() {
            food = null; // For simplicity, we do not place new food after consumption in this demo
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point bodyPart : body) {
                if (bodyPart.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position occupied by snake body");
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
            return x == point.x &&
                   y == point.y;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}