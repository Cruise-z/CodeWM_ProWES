
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // no-op since default RIGHT
        game.move();
        game.setFoodPosition(3, 2);
        game.move();
        game.changeDirection(Direction.UP);
        game.move();
        game.changeDirection(Direction.RIGHT);
        game.move();
        game.changeDirection(Direction.UP);  // Ignored: immediate reversal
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
            int cx = width / 2;
            int cy = height / 2;
            body.add(new Point(cx, cy));
            body.add(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.add(new Point(cx, cy));
            body.add(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN)
                || (this.direction == Direction.DOWN && direction == Direction.UP)
                || (this.direction == Direction.LEFT && direction == Direction.RIGHT)
                || (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) return;

            int hx = getHeadPosition().x;
            int hy = getHeadPosition().y;
            int nx, ny;
            switch (direction) {
                case UP:
                    nx = hx;
                    ny = hy - 1;
                    break;
                case DOWN:
                    nx = hx;
                    ny = hy + 1;
                    break;
                case LEFT:
                    nx = hx - 1;
                    ny = hy;
                    break;
                default: // RIGHT
                    nx = hx + 1;
                    ny = hy;
            }

            if (nx < 0 || ny < 0 || nx >= width || ny >= height || isColliding(nx, ny)) {
                gameOver = true;
                return;
            }

            if (food != null && food.equals(new Point(nx, ny))) {
                score++;
                body.addFirst(new Point(nx, ny));
                food = null;
            } else {
                body.removeLast(); // Move tail forward
                body.addFirst(new Point(nx, ny));
            }
        }

        private boolean isColliding(int x, int y) {
            for (Point point : body) {
                if (point.x == x && point.y == y) return true;
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Coordinates out of bounds");
            }
            for (Point point : body) {
                if (point.x == x && point.y == y) {
                    throw new IllegalArgumentException("Coordinates are occupied by the snake body");
                }
            }
            this.food = new Point(x, y);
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
            return p.x == x && p.y == y;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }
}