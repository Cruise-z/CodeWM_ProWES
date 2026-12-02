import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.changeDirection(Direction.LEFT); // Ignored
        snakeGame.move(); // Move to (4, 2)
        snakeGame.setFoodPosition(4, 3);
        snakeGame.move(); // Move to (4, 3), eat food, score becomes 1, length becomes 3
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
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // head
            body.addLast(new Point(cx - 1, cy)); // tail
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
            if (!canChangeDirection(direction)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextHead(head);

            if (collidesWithWall(newHead) || collidesWithSelf(newHead)) {
                gameOver = true;
            } else if (newHead.equals(food)) {
                consumeFood(newHead);
            } else {
                moveSnake(newHead);
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean canChangeDirection(Direction direction) {
            return !this.direction.isOpposite(direction);
        }

        private Point getNextHead(Point head) {
            int nextX = head.x;
            int nextY = head.y;
            switch (direction) {
                case UP:
                    nextY -= 1;
                    break;
                case DOWN:
                    nextY += 1;
                    break;
                case LEFT:
                    nextX -= 1;
                    break;
                case RIGHT:
                    nextX += 1;
                    break;
            }
            return new Point(nextX, nextY);
        }

        private boolean collidesWithWall(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean collidesWithSelf(Point point) {
            return body.stream().anyMatch(p -> p.equals(point));
        }

        private void consumeFood(Point newHead) {
            score += 1;
            body.addFirst(newHead);
            food = null;
        }

        private void moveSnake(Point newHead) {
            body.addFirst(newHead);
            body.removeLast();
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
            int result = 31;
            result = 31 * result + Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT;

        public boolean isOpposite(Direction direction) {
            return (this == UP && direction == DOWN) ||
                   (this == DOWN && direction == UP) ||
                   (this == LEFT && direction == RIGHT) ||
                   (this == RIGHT && direction == LEFT);
        }
    }
}