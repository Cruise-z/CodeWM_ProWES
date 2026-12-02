
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // no-op since default RIGHT
        game.move();
        game.reset();
        game.setFoodPosition(3, 2);
        game.changeDirection(Direction.RIGHT);
        game.move();
        game.changeDirection(Direction.UP);
        game.move();
        game.changeDirection(Direction.UP); // no-op, cannot go back on itself
    }

    static class SnakeGame {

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
            this.body.add(new Point(cx, cy));
            this.body.add(new Point(cx - 1, cy));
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
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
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

            int x = getHeadPosition().x;
            int y = getHeadPosition().y;

            switch (direction) {
                case UP:
                    y--;
                    break;
                case DOWN:
                    y++;
                    break;
                case LEFT:
                    x--;
                    break;
                case RIGHT:
                    x++;
                    break;
            }

            if (x < 0 || x >= width || y < 0 || y >= height) {
                gameOver = true;
                return;
            }

            for (Point segment : body) {
                if (x == segment.x && y == segment.y) {
                    gameOver = true;
                    return;
                }
            }

            Point newHead = new Point(x, y);

            if (food != null && food.equals(newHead)) {
                score++;
                body.addFirst(newHead);
                food = null;
            } else {
                body.removeLast();
                body.addFirst(newHead);
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position");
            }
            for (Point segment : body) {
                if (x == segment.x && y == segment.y) {
                    throw new IllegalArgumentException("Invalid food position");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    static class Point {

        public final int x;
        public final int y;

        Point(int x, int y) {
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

    static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}