
import java.util.Deque;
import java.util.ArrayDeque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT);  // no-op since default RIGHT
        snakeGame.move();
        // Deterministic demo: advance, check collisions, update body/score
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
            int cx = width / 2;
            int cy = height / 2;
            this.body.clear();
            this.body.add(new Point(cx, cy));
            this.body.add(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Point getHeadPosition() {
            if (!body.isEmpty()) {
                return body.peekFirst();
            }
            return null;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if ((this.direction == Direction.UP && direction == Direction.DOWN)
                || (this.direction == Direction.DOWN && direction == Direction.UP)
                || (this.direction == Direction.LEFT && direction == Direction.RIGHT)
                || (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) return;

            int hx = getHeadPosition().x;
            int hy = getHeadPosition().y;

            switch (direction) {
                case UP:
                    hy--;
                    break;
                case DOWN:
                    hy++;
                    break;
                case LEFT:
                    hx--;
                    break;
                case RIGHT:
                    hx++;
                    break;
            }

            // Wall collision check
            if (hx < 0 || hx >= width || hy < 0 || hy >= height) {
                gameOver = true;
                return;
            }

            // Self collision check
            for (Point segment : body) {
                if (segment.x == hx && segment.y == hy) {
                    gameOver = true;
                    return;
                }
            }

            // Move snake head
            Point newHead = new Point(hx, hy);
            body.addFirst(newHead);

            // Food consumption check
            if (food != null && food.equals(newHead)) {
                score++;
                food = null;  // Food is eaten
            } else {
                body.removeLast();  // Normal snake movement, tail removed
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Position out of bounds");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Position occupied by snake body");
                }
            }
            food = new Point(x, y);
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
        public boolean equals(Object obj) {
            if (!(obj instanceof Point)) return false;
            Point p = (Point) obj;
            return x == p.x && y == p.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }
}