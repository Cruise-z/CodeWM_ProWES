import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT);
        game.move();  // Head should move to (1, 2)
        game.setFoodPosition(2, 2);  // Place food on (2, 2)
        game.changeDirection(Direction.DOWN);  // Change to move down
        game.move();  // Head will move to (1, 3)
        game.changeDirection(Direction.RIGHT);  // Change to move right
        game.move();  // Head will move to (2, 3)
        game.changeDirection(Direction.UP);  // Change to move up
        game.move();  // Head will move to (2, 2) and eat food, grow to length 3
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
            initialize();
        }

        private void initialize() {
            int centerX = width / 2;
            int centerY = height / 2;
            body = new ArrayDeque<>();
            body.add(new Point(centerX, centerY));
            body.add(new Point(centerX - 1, centerY));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            body.clear();
            initialize();
        }

        public Main.Point getHeadPosition() {
            return body.peek();
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (!isOpposite(this.direction, direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();

            Point newHead = new Point(head.x, head.y);

            switch (direction) {
                case UP:
                    newHead.y--;
                    break;
                case DOWN:
                    newHead.y++;
                    break;
                case LEFT:
                    newHead.x--;
                    break;
                case RIGHT:
                    newHead.x++;
                    break;
            }

            if (outOfBounds(newHead) || bodyContainsPoint(newHead)) {
                gameOver = true;
                return;
            }

            body.push(newHead); // Add newHead to front

            if (food != null && newHead.equals(food)) {
                food = null;   // Eat food
                score++; // Increment score
                return;       // Do not pop tail, snake length increases
            }

            body.pollLast();  // Pop Tail
        }

        private boolean foodIsPlacedAt(int x, int y) {
            return (food != null && food.x == x && food.y == y);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Position is out-of-bounds.");
            }
            if (body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Position is already occupied by the body of snake.");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean isOpposite(Direction dir, Direction other) {
            return (dir == Direction.UP && other == Direction.DOWN) ||
                   (dir == Direction.DOWN && other == Direction.UP) ||
                   (dir == Direction.LEFT && other == Direction.RIGHT) ||
                   (dir == Direction.RIGHT && other == Direction.LEFT);
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean bodyContainsPoint(Point point) {
            return body.size() > 2 && body.contains(point); // Head touching neck doesn't end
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
            int result = Integer.hashCode(x);
            return 31 * result + y;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}