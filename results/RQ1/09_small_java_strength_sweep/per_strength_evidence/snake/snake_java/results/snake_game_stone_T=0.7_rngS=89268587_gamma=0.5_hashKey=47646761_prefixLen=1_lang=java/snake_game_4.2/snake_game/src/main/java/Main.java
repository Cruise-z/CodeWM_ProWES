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
            body = new ArrayDeque<>();
            body.add(new Point(cx, cy));
            body.add(new Point(cx - 1, cy));
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            int newX = head.getX();
            int newY = head.getY();

            switch (direction) {
                case UP:
                    newY--;
                    break;
                case DOWN:
                    newY++;
                    break;
                case LEFT:
                    newX--;
                    break;
                case RIGHT:
                    newX++;
                    break;
            }

            Point newHead = new Point(newX, newY);

            if (isOutOfBounds(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (newHead.equals(food)) {
                score++;
                body.addFirst(newHead);
                food = null;
            } else {
                body.removeLast();
                body.addFirst(newHead);
            }
        }

        private boolean isOutOfBounds(Point point) {
            return point.getX() < 0 || point.getX() >= width || point.getY() < 0 || point.getY() >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point segment : body) {
                if (segment.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position");
            }
            Point foodPosition = new Point(x, y);
            if (body.contains(foodPosition)) {
                throw new IllegalArgumentException("Food position occupied by snake body");
            }
            food = foodPosition;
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
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Point)) return false;
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return 31 * x + y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}