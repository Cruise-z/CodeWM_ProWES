import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move RIGHT onto food, consume food, score++, length++
        snakeGame.changeDirection(Direction.LEFT); // Change direction to LEFT
        snakeGame.move(); // Move LEFT from (3, 2) to (2, 2)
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

        public void reset() {
            initializeGame();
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
            if (this.direction == Direction.UP && direction != Direction.DOWN ||
                this.direction == Direction.DOWN && direction != Direction.UP ||
                this.direction == Direction.LEFT && direction != Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction != Direction.LEFT) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextHeadPosition(head);

            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null; // Clear food after consumption
            } else {
                body.removeLast(); // Remove tail if food is not consumed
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
                    throw new IllegalStateException("Invalid direction");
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
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point bodyPart : body) {
                if (bodyPart.x == x && bodyPart.y == y) {
                    throw new IllegalArgumentException("Food position occupied by snake");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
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
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}