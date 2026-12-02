
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a sample snake game and perform deterministic moves
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT); // redundant, already default is RIGHT
        game.move();
        game.setFoodPosition(3, 2);
        game.move(); // Eat food at (3,2)
        game.move(); // Move again
    }

    public static class SnakeGame {
        private int width;
        private int height;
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
            score = 0;
            gameOver = false;
            food = null;
            direction = Direction.RIGHT;
            body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addLast(new Point(cx - 1, cy));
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
            if (oppositeDirection(this.direction, direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = new Point(0, 0);

            switch (direction) {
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
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null; // Food consumed, wait for new food position
            } else {
                body.removeLast(); // Normal move, remove tail
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point point : body) {
                if (point.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position conflicts with snake body");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean isCollision(Point head) {
            for (Point point : body) {
                if (head.equals(point)) {
                    return true; // Self-collision
                }
            }
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height; // Wall collision
        }

        private boolean oppositeDirection(Direction oldDir, Direction newDir) {
            return (oldDir == Direction.UP && newDir == Direction.DOWN) ||
                   (oldDir == Direction.DOWN && newDir == Direction.UP) ||
                   (oldDir == Direction.LEFT && newDir == Direction.RIGHT) ||
                   (oldDir == Direction.RIGHT && newDir == Direction.LEFT);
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
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}