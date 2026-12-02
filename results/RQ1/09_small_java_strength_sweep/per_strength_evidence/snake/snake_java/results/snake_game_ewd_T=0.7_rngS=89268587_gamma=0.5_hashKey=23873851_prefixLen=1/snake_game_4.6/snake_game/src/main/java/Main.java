import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

class Main {
    public static void main(String[] args) {
        // Demo of snake game
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move(); // Advance head to (1,2), no collision, food not placed, score = 0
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
            int centerX = width / 2;
            int centerY = height / 2;
            this.body.add(new Point(centerX, centerY));
            this.body.add(new Point(centerX - 1, centerY));
        }

        public void reset() {
            body.clear();
            this.body.add(new Point(width / 2, height / 2));
            this.body.add(new Point(width / 2 - 1, height / 2));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Main.Point getHeadPosition() {
            return body.peekFirst();
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction != Direction.UP) ||
                (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = new Point(head.x + getMovement(direction)[0], head.y + getMovement(direction)[1]);

            if (outOfBounds(nextHead) || body.contains(nextHead)) {
                this.gameOver = true;
                return;
            }

            if (food != null && food.equals(nextHead)) {
                this.body.addFirst(food);
                this.score++;
                this.food = null;
            } else {
                this.body.removeLast();
                this.body.addFirst(nextHead);
            }
        }

        public void setFoodPosition(int x, int y) {
            Point foodPosition = new Point(x, y);

            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Position is out of bounds.");
            }

            if (body.contains(foodPosition)) {
                throw new IllegalArgumentException("Position is already occupied by the snake.");
            }

            this.food = foodPosition;
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private int[] getMovement(Direction direction) {
            switch (direction) {
                case UP:
                    return new int[] {0, -1};
                case DOWN:
                    return new int[] {0, 1};
                case LEFT:
                    return new int[] {-1, 0};
                case RIGHT:
                    return new int[] {1, 0};
                default:
                    throw new UnsupportedOperationException("Unexpected direction");
            }
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }

    public static final class Point extends java.awt.Point {
        public Point(int x, int y) {
            super(x, y);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj instanceof java.awt.Point) {
                Point point = (Point) obj;
                return x == point.x && y == point.y;
            }
            return false;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(this.x);
            result = 31 * result + Integer.hashCode(this.y);
            return result;
        }

        @Override
        public String toString() {
            return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
        }
    }
}