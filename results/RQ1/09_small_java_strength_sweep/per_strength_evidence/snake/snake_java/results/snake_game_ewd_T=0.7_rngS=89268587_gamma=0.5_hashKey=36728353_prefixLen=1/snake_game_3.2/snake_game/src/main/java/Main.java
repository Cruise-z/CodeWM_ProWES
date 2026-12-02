import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT);
        snakeGame.move();
        snakeGame.move();
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Snake consumes food and grows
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
            reset();
        }

        public void reset() {
            body = new ArrayDeque<>();
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
            food = null;

            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // Head
            body.addFirst(new Point(cx - 1, cy)); // Tail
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
            if (!oppositeDirections(this.direction, direction)) {
                this.direction = direction;
            }
        }

        private boolean oppositeDirections(Direction current, Direction next) {
            if (current == Direction.UP && next == Direction.DOWN) return true;
            if (current == Direction.DOWN && next == Direction.UP) return true;
            if (current == Direction.LEFT && next == Direction.RIGHT) return true;
            if (current == Direction.RIGHT && next == Direction.LEFT) return true;
            return false;
        }

        public void move() {
            if (gameOver) return;

            Point head = new Point(getHeadPosition());
            switch (direction) {
                case UP:
                    head.y--;
                    break;
                case DOWN:
                    head.y++;
                    break;
                case LEFT:
                    head.x--;
                    break;
                case RIGHT:
                    head.x++;
                    break;
            }

            if (outOfBounds(head) || selfCollision(head)) {
                gameOver = true;
            } else if (food != null && head.equals(food)) {
                body.addFirst(head);
                score++;
                food = null;
            } else {
                body.addFirst(head);
                body.removeLast();
            }
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean selfCollision(Point point) {
            for (Point bodyPart : body) {
                if (!body.getFirst().equals(point) && bodyPart.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (outOfBounds(new Point(x, y))) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            for (Point bodyPart : body) {
                if (bodyPart.x == x && bodyPart.y == y) {
                    throw new IllegalArgumentException("Food cannot overlap snake body");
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
            if (this == obj) return true;
            if (!(obj instanceof Point)) return false;
            Point that = (Point) obj;
            return x == that.x && y == that.y;
        }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + x;
            result = prime * result + y;
            return result;
        }
    }
}