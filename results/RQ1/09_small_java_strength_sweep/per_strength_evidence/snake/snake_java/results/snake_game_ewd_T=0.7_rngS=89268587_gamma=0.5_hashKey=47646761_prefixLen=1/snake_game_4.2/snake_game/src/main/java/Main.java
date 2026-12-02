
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
            if ((this.direction == Direction.RIGHT && direction == Direction.LEFT) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition(head);

            if (isWallCollision(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            if (food != null && food.equals(nextHead)) {
                body.addFirst(newHead);
                score++;
                food = null;
            } else {
                body.removeLast(); // tail removed
                body.addFirst(newHead);  // new head added
            }
        }

        private Point getNextHeadPosition(Point head) {
            int x = head.getX();
            int y = head.getY();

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
            return new Point(x, y);
        }

        private boolean isWallCollision(Point point) {
            int x = point.getX();
            int y = point.getY();

            if (x < 0 || x >= width || y < 0 || y >= height) {
                return true;
            }
            return false;
        }

        private boolean isSelfCollision(Point point) {
            for (Point segment : body) {
                if (point.getX() == segment.getX() && point.getY() == segment.getY()) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position");
            }
            if (body.stream().anyMatch(segment -> segment.getX() == x && segment.getY() == y)) {
                throw new IllegalArgumentException("Snake occupies food position");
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

        private final int x;
        private final int y;

        public Point(int x, int y) {
            if (x < 0 || y < 0) {
                throw new IllegalArgumentException("Coordinates cannot be negative");
            }
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point point)) return false;
            return x == point.getX() && y == point.getY();
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ')';
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }
}