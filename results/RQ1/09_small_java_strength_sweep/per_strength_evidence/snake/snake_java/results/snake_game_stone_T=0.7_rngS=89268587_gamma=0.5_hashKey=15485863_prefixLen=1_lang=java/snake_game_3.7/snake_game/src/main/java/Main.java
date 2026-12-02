import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.move(); // Move RIGHT to (2,2) -> (3,2)
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT to (3,2) -> (4,2), eat food, score++, grow
        snakeGame.move(); // Move RIGHT to (4,2) -> (5,2), game over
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
            body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));       // Head
            body.addLast(new Point(cx - 1, cy));    // Tail
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
        }

        public Point getHeadPosition() {
            return new Point(body.getFirst().x, body.getFirst().y); // Return a copy to prevent mutation
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (this.direction == Direction.LEFT && direction == Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction == Direction.LEFT ||
                this.direction == Direction.UP && direction == Direction.DOWN ||
                this.direction == Direction.DOWN && direction == Direction.UP) {
                return; // Ignore opposite direction change
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextHeadPosition();

            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            if (newHead.equals(food)) {
                consumeFood(newHead);
            } else {
                body.pollLast(); // Remove tail
                body.addFirst(newHead);
            }
        }

        private Point getNextHeadPosition() {
            Point head = body.peekFirst();
            int newX = head.x;
            int newY = head.y;

            switch (direction) {
                case RIGHT:
                    newX += 1;
                    break;
                case LEFT:
                    newX -= 1;
                    break;
                case UP:
                    newY -= 1;
                    break;
                case DOWN:
                    newY += 1;
                    break;
            }

            return new Point(newX, newY);
        }

        private boolean isWallCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point segment : body) {
                if (segment.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        private void consumeFood(Point newHead) {
            score++;
            body.addFirst(newHead);
            food = null;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position is occupied by snake");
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
}