
import java.util.Deque;
import java.util.ArrayDeque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT);  // no-op since default RIGHT
        snakeGame.move();
        // Deterministic demo: advance, check collisions, update body/score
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
            int cx = width / 2;
            int cy = height / 2;
            body.add(new Point(cx, cy));
            body.add(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.add(new Point(cx, cy));
            body.add(new Point(cx - 1, cy));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Point getHeadPosition() {
            if (!gameOver && !body.isEmpty()) {
                return body.peekFirst();
            }
            return body.peekFirst();
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if ((this.direction == Direction.UP && direction == Direction.DOWN)
                || (this.direction == Direction.DOWN && direction == Direction.UP)
                || (this.direction == Direction.LEFT && direction == Direction.RIGHT)
                || (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point currentHead = body.peekFirst();
            int x = currentHead.x;
            int y = currentHead.y;
            int newX, newY;
            switch (direction) {
                case UP:
                    newX = x;
                    newY = y - 1;
                    break;
                case DOWN:
                    newX = x;
                    newY = y + 1;
                    break;
                case LEFT:
                    newX = x - 1;
                    newY = y;
                    break;
                case RIGHT:
                    newX = x + 1;
                    newY = y;
                    break;
                default:
                    throw new IllegalStateException("Invalid direction");
            }
            if (isWallCollision(newX, newY) || isSelfCollision(new Point(newX, newY))) {
                gameOver = true;
                return;
            }
            if (food != null && food.equals(new Point(newX, newY))) {
                body.push(new Point(newX, newY));
                score++;
                food = null;
            } else {
                body.push(new Point(newX, newY));
                body.pollLast(); // removes the tail if food is not found
            }
        }

        private boolean isWallCollision(int x, int y) {
            return x < 0 || x >= width || y < 0 || y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point segment : body) {
                if (point.equals(segment)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid coordinates for food position.");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Food position occupied by the snake.");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class Point {
        private final int x;
        private final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof Point point)) {
                return false;
            }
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