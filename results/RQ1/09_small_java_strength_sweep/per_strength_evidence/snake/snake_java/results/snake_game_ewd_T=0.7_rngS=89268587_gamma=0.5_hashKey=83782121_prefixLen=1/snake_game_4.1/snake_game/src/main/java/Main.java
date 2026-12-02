import java.util.Deque;
import java.util.LinkedList;
import java.awt.Point;

public class Main {

    public static class SnakeGame {
        public static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

        public int width;
        public int height;
        public Deque<Point> body;
        public Direction direction;
        public Point food;
        public int score;
        public boolean gameOver;

        public SnakeGame(int width, int height) {
            initialize(width, height);
        }

        public void initialize(int width, int height) {
            this.width = width;
            this.height = height;
            this.body = new LinkedList<>();
            this.direction = DEFAULT_DIRECTION;
            this.food = null;
            this.score = 0;
            this.gameOver = false;
            placeInitialBody();
        }

        public void reset() {
            initialize(this.width, this.height);
        }

        public Point getHeadPosition() {
            return this.body.getFirst();
        }

        public int getScore() {
            return this.score;
        }

        public boolean isGameOver() {
            return this.gameOver;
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
            if (this.gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = null;

            switch (this.direction) {
                case UP:
                    newHead = new Point(head.x, head.y - 1);
                    break;
                case DOWN:
                    newHead = new Point(head.x, head.y + 1);
                    break;
                case LEFT:
                    newHead = new Point(head.x - 1, head.y);
                    break;
                case RIGHT:
                    newHead = new Point(head.x + 1, head.y);
                    break;
            }

            if (isCollision(newHead)) {
                this.gameOver = true;
                return;
            }

            if (newHead.equals(this.food)) { // Consume food
                this.score++;
                this.body.addFirst(newHead);
            } else { // Normal move
                this.body.removeLast();
                this.body.addFirst(newHead);
            }

            if (newHead.equals(this.food)) { // Place new food after consumption
                this.food = null;
            }
        }

        public void setFoodPosition(int x, int y) {
            if (isWithinBounds(new Point(x, y)) && !body.contains(new Point(x, y))) {
                this.food = new Point(x, y);
            } else {
                throw new IllegalArgumentException("Invalid food position");
            }
        }

        public int getSnakeLength() {
            return this.body.size();
        }

        private boolean isCollision(Point point) {
            return !isWithinBounds(point) || bodyContains(point);
        }

        private boolean bodyContains(Point point) {
            for (Point p : body) {
                if (p.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isWithinBounds(Point point) {
            return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
        }

        private void placeInitialBody() {
            Point headPosition = new Point(width / 2, height / 2);
            Point tailPosition = new Point(width / 2 - 1, height / 2);
            body.addFirst(headPosition);
            body.addLast(tailPosition);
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
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point)) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        snakeGame.move();
    }
}