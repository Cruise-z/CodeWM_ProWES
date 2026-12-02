import java.awt.Point;
import java.util.Deque;
import java.util.ArrayDeque;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.move(); // Move to (1, 0)
        game.move(); // Move to (2, 0)
        game.setFoodPosition(3, 0);
        game.move(); // Move to (3, 0) and consume food
        game.move(); // Move to (4, 0)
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
            body.clear();
            body.addFirst(new Point(getCenterX(), getCenterY()));
            body.addFirst(new Point(getCenterX() - 1, getCenterY()));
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
            if (!isValidDirection(direction)) {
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

            if (isOutOfBounds(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (!isValidFoodPosition(x, y)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point getNextHead(Point currentHead) {
            switch (direction) {
                case UP:
                    return new Point(currentHead.x, currentHead.y - 1);
                case DOWN:
                    return new Point(currentHead.x, currentHead.y + 1);
                case LEFT:
                    return new Point(currentHead.x - 1, currentHead.y);
                case RIGHT:
                    return new Point(currentHead.x + 1, currentHead.y);
                default:
                    throw new IllegalStateException("Unexpected direction: " + direction);
            }
        }

        private boolean isOutOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point bodyPart : body) {
                if (point.equals(bodyPart)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                return false;
            }
            for (Point bodyPart : body) {
                if (bodyPart.x == x && bodyPart.y == y) {
                    return false;
                }
            }
            return true;
        }

        private boolean isValidDirection(Direction newDirection) {
            if (this.direction == Direction.UP && newDirection == Direction.DOWN) return false;
            if (this.direction == Direction.DOWN && newDirection == Direction.UP) return false;
            if (this.direction == Direction.LEFT && newDirection == Direction.RIGHT) return false;
            if (this.direction == Direction.RIGHT && newDirection == Direction.LEFT) return false;
            return true;
        }

        private int getCenterX() {
            return width / 2;
        }

        private int getCenterY() {
            return height / 2;
        }
    }

    public static enum Direction {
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
            int result = 31;
            result = 31 * result + Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }
}