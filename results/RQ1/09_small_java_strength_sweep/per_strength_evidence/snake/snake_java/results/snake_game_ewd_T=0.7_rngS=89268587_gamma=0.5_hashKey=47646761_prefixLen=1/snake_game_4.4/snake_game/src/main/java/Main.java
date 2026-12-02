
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
        private final Deque<Point> body;
        private Direction direction;
        private Point food;
        private int score;
        private boolean gameOver;

        public SnakeGame(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Grid dimensions must be greater than zero");
            }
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
            if (body.isEmpty()) {
                throw new IllegalStateException("Snake's body is empty.");
            }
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
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) return;

            int cx = getHeadPosition().x;
            int cy = getHeadPosition().y;

            int nx = cx;
            int ny = cy;
            switch (direction) {
                case UP:
                    ny--;
                    break;
                case DOWN:
                    ny++;
                    break;
                case LEFT:
                    nx--;
                    break;
                case RIGHT:
                    nx++;
                    break;
            }

            if (nx < 0 || ny < 0 || nx >= width || ny >= height || isBodySegment(nx, ny)) {
                gameOver = true;
                return;
            }

            if (food != null && food.equals(getNewPosition(nx, ny))) {
                body.add(new Point(nx, ny));
                score++;
                food = null;
            } else {
                body.pollLast(); // Move tail forward
                body.add(new Point(nx, ny));
            }
        }

        private Point getNewPosition(int x, int y) {
            return new Point(x, y);
        }

        private boolean isBodySegment(int x, int y) {
            for (Point point : body) {
                if (point.equals(getNewPosition(x, y))) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position");
            }
            if (isBodySegment(x, y)) {
                throw new IllegalArgumentException("Food position is occupied by the snake body");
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
            if (x < 0 || y < 0) {
                throw new IllegalArgumentException("Coordinates must be non-negative");
            }
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point point)) return false;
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