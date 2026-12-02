import java.util.Deque;
import java.util.ArrayDeque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT); // no-op since default RIGHT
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
            this.body = new ArrayDeque<>();
            this.score = 0;
            this.gameOver = false;
            int cx = width / 2;
            int cy = height / 2;
            this.body.add(new Point(cx, cy));
            this.body.add(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.food = null;
        }

        public void reset() {
            if (body.size() > 2) {
                body.clear();
            }
            int cx = width / 2;
            int cy = height / 2;
            body.add(new Point(cx, cy));
            body.add(new Point(cx - 1, cy));
            this.score = 0;
            this.gameOver = false;
            this.direction = Direction.RIGHT;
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
            if (this.direction == Direction.UP && direction != Direction.DOWN ||
                this.direction == Direction.DOWN && direction != Direction.UP ||
                this.direction == Direction.LEFT && direction != Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction != Direction.LEFT) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            int cx = head.getX();
            int cy = head.getY();

            switch (direction) {
                case UP:
                    cy--;
                    break;
                case DOWN:
                    cy++;
                    break;
                case LEFT:
                    cx--;
                    break;
                case RIGHT:
                    cx++;
                    break;
            }

            if (cx < 0 || cx >= width || cy < 0 || cy >= height || isCollidingWithBody(cx, cy)) {
                gameOver = true;
                return;
            }

            Point newHead = new Point(cx, cy);

            if (food != null && newHead.equals(food)) {
                body.push(newHead);
                score++;
                food = null;
            } else {
                body.push(newHead);
                body.pollLast();
            }
        }

        private boolean isCollidingWithBody(int x, int y) {
            for (Point point : body) {
                if (point.getX() == x && point.getY() == y) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || isCollidingWithBody(x, y)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public static enum Direction {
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