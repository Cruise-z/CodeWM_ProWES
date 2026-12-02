import java.awt.Point;
import java.util.Deque;
import java.util.ArrayDeque;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.move(); // Move to (3, 2)
        game.move(); // Move to (4, 2)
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
            reset();
        }

        public void reset() {
            this.body.clear();
            this.body.addFirst(new Point(width / 2, height / 2)); // head
            this.body.addFirst(new Point((width / 2) - 1, height / 2)); // tail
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

            Point head = body.peekFirst();
            Point nextHead = getNextHead(head);

            if (outOfBounds(nextHead) || selfCollision(nextHead)) {
                gameOver = true;
            } else if (food != null && food.equals(nextHead)) {
                body.addFirst(nextHead);
                score++;
                food = null; // food consumed
            } else {
                body.addFirst(nextHead);
                body.removeLast(); // move tail
            }
        }

        public void setFoodPosition(int x, int y) {
            if (outOfBounds(new Point(x, y))) {
                throw new IllegalArgumentException("Food position is out of bounds.");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Food cannot overlap snake body segment.");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point getNextHead(Point currentHead) {
            Point nextHead = new Point(currentHead);

            switch (direction) {
                case UP:
                    nextHead.y--;
                    break;
                case DOWN:
                    nextHead.y++;
                    break;
                case LEFT:
                    nextHead.x--;
                    break;
                case RIGHT:
                    nextHead.x++;
                    break;
            }

            return nextHead;
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean selfCollision(Point point) {
            for (Point segment : body) {
                if (!body.peekFirst().equals(point) && segment.equals(point)) {
                    return true;
                }
            }
            return false;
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
            int result = 31;
            result = 37 * result + Integer.hashCode(x);
            result = 37 * result + Integer.hashCode(y);
            return result;
        }
    }
}