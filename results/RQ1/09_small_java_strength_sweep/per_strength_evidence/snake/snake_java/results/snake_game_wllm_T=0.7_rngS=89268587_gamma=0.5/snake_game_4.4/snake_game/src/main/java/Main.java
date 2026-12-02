
import java.util.Deque;
import java.util.LinkedList;

public class Main {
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
            this.body = new LinkedList<>();
            this.direction = Direction.RIGHT;
            this.food = null;
            this.score = 0;
            this.gameOver = false;
            initSnake();
        }

        private void initSnake() {
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
        }

        public void reset() {
            body.clear();
            initSnake();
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
            if (opposite(direction, this.direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean opposite(Direction d1, Direction d2) {
            return (d1 == Direction.UP && d2 == Direction.DOWN) ||
                   (d1 == Direction.DOWN && d2 == Direction.UP) ||
                   (d1 == Direction.LEFT && d2 == Direction.RIGHT) ||
                   (d1 == Direction.RIGHT && d2 == Direction.LEFT);
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = new Point(
                    head.x + (direction == Direction.RIGHT ? 1 : (direction == Direction.LEFT ? -1 : 0)),
                    head.y + (direction == Direction.DOWN ? 1 : (direction == Direction.UP ? -1 : 0))
            );

            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
            }
        }

        private boolean isCollision(Point head) {
            if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
                return true; // Wall collision
            }
            for (Point segment : body) {
                if (!segment.equals(getHeadPosition()) && head.equals(segment)) {
                    return true; // Self collision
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
        UP, DOWN, LEFT, RIGHT;
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Small demo with deterministic moves, returns without IO or side effects
    }
}