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

            // Wall collision
            if (!isValidPosition(nextHead)) {
                gameOver = true;
                return;
            }

            // Self collision
            if (body.contains(nextHead)) {
                gameOver = true;
                return;
            }

            // Food collision
            if (nextHead.equals(food)) {
                body.addFirst(nextHead); // eat food and grow
                score += 1;
                food = null; // food eaten
                return;
            }

            // Normal movement
            body.addFirst(nextHead); // move head
            body.removeLast(); // drop old tail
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

        private boolean isValidPosition(Point point) {
            return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
        }

        public void setFoodPosition(int x, int y) {
            Point foodPoint = new Point(x, y);
            if (!isValidPosition(foodPoint) || body.contains(foodPoint)) {
                throw new IllegalArgumentException("Food cannot be set at (" + x + ", " + y + ") as it's invalid or within snake body");
            }
            this.food = foodPoint;
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}