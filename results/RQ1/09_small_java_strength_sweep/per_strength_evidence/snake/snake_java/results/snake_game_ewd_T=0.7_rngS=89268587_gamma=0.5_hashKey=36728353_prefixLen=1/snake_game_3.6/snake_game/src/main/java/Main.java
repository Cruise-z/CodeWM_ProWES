import java.awt.Point;
import java.util.Deque;
import java.util.LinkedList;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        snakeGame.move(); // Advance head to (3, 2)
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
            this.body = new LinkedList<>();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            reset();
        }

        public void reset() {
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // head
            body.addLast(new Point(cx - 1, cy)); // tail
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Point getHeadPosition() {
            return new Point(body.getFirst());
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
            moveHead(head);
            if (outOfBounds(head) || selfCollision(head)) {
                gameOver = true;
            } else if (food != null && head.equals(food)) {
                consumeFood(head);
            } else {
                shiftBody(head);
            }
        }

        private void moveHead(Point head) {
            if (direction == Direction.RIGHT) head.x += 1;
            if (direction == Direction.LEFT) head.x -= 1;
            if (direction == Direction.UP) head.y -= 1;
            if (direction == Direction.DOWN) head.y += 1;
            body.addFirst(head);
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean selfCollision(Point point) {
            for (int i = 1; i < body.size(); i++) {
                if (point.equals(body.toArray(new Point[0])[i])) {
                    return true;
                }
            }
            return false;
        }

        private void consumeFood(Point head) {
            score += 1;
            body.addFirst(head);
            food = null;
        }

        private void shiftBody(Point head) {
            body.addFirst(head);
            body.removeLast();
        }

        public void setFoodPosition(int x, int y) {
            if (outOfBounds(new Point(x, y))) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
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
        UP, DOWN, LEFT, RIGHT;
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
            final int prime = 31;
            int result = 1;
            result = prime * result + Integer.hashCode(x);
            result = prime * result + Integer.hashCode(y);
            return result;
        }
    }
}