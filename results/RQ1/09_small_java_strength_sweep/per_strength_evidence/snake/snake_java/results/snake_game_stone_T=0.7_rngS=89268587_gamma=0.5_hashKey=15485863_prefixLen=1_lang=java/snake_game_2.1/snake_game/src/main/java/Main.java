import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from (3, 2) to (4, 2) and consume food
        snakeGame.move(); // Move RIGHT from (4, 2) to (5, 2) and hit wall, game over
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
            int cx = width / 2;
            int cy = height / 2;
            body.clear();
            body.addFirst(new Point(cx, cy)); // Head
            body.addLast(new Point(cx - 1, cy)); // Tail
            food = null;
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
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
            Point nextHead = getNextHeadPosition(head);

            if (isWallCollision(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            if (nextHead.equals(food)) {
                score++;
                body.addFirst(nextHead);
                food = null;
            } else {
                body.addFirst(nextHead);
                body.removeLast();
            }
        }

        private Point getNextHeadPosition(Point head) {
            int nx = head.x;
            int ny = head.y;
            switch (direction) {
                case UP:
                    ny--;
                    break;
                case DOWN:
                    ny++;
                    break;
                case LEFT:
                    nx--;
                    break;
                case RIGHT:
                    nx++;
                    break;
            }
            return new Point(nx, ny);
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
                    throw new IllegalArgumentException("Food position cannot overlap with snake body");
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
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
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
        UP, DOWN, LEFT, RIGHT
    }
}