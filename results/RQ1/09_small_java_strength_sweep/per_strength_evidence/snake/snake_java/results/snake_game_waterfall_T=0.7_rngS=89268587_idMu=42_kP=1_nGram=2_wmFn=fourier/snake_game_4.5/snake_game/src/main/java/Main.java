import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);

        // Perform a few deterministic moves
        game.move();  // Move RIGHT from (2,2) to (3,2)
        game.move();  // Move RIGHT from (3,2) to (4,2)

        // Reset the game
        game.reset();

        // Change direction and move again
        game.changeDirection(Direction.LEFT);
        game.move();  // Move LEFT from (2,2) to (1,2)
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
            initializeGame();
        }

        public void reset() {
            initializeGame();
        }

        private void initializeGame() {
            int centerX = width / 2;
            int centerY = height / 2;
            body = new ArrayDeque<>();
            body.addFirst(new Point(centerX, centerY));
            body.addFirst(new Point(centerX - 1, centerY));
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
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

            Point head = body.peekFirst();
            Point nextHead = getNextHeadPosition(head);

            if (isWallCollision(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            if (nextHead.equals(food)) {
                score++;
                body.addFirst(nextHead);
                food = null; // Food is consumed
            } else {
                body.addFirst(nextHead);
                body.removeLast(); // Move the tail
            }
        }

        private Point getNextHeadPosition(Point head) {
            switch (direction) {
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case RIGHT:
                    return new Point(head.x + 1, head.y);
                default:
                    throw new IllegalStateException("Unexpected direction");
            }
        }

        private boolean isWallCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || isBodyPosition(x, y)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        private boolean isBodyPosition(int x, int y) {
            for (Point bodyPart : body) {
                if (bodyPart.x == x && bodyPart.y == y) {
                    return true;
                }
            }
            return false;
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
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }
}