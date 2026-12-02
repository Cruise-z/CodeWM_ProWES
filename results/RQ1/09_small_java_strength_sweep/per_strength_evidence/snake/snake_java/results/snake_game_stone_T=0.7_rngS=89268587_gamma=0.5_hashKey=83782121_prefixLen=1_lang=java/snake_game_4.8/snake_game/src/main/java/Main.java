import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        
        snakeGame.move();
        snakeGame.getHeadPosition(); // Should be (2, 3)
        
        snakeGame.changeDirection(Direction.UP); // No-op since direction=DOWN is opposite
        snakeGame.move();
        snakeGame.getHeadPosition(); // Should be (2, 2)
        
        snakeGame.setFoodPosition(3, 1);
        snakeGame.move();
        snakeGame.getHeadPosition(); // Should be (2, 1)
        
        snakeGame.getScore(); // Should be 1
        snakeGame.getSnakeLength(); // Should be 3
        snakeGame.isGameOver(); // Should be false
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
            this.body = new LinkedList<>();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            initializeSnakePosition();
        }

        private void initializeSnakePosition() {
            int startX = width / 2;
            int startY = height / 2;
            body.addFirst(new Point(startX, startY));
            body.addLast(new Point(startX - 1, startY));
        }

        public void reset() {
            body.clear();
            initializeSnakePosition();
            direction = Direction.RIGHT;
            score = 0;
            food = null;
            gameOver = false;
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
            if (this.direction == Direction.UP && direction == Direction.DOWN ||
                this.direction == Direction.DOWN && direction == Direction.UP ||
                this.direction == Direction.LEFT && direction == Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction == Direction.LEFT) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = null;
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
                food = null;
            } else {
                body.pollLast();
            }
        }

        private boolean isCollision(Point point) {
            return point.x < 0 || point.y < 0 || point.x >= width || point.y >= height || body.contains(point);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || y < 0 || x >= width || y >= height || body.stream().anyMatch(bodySegment -> bodySegment.x == x && bodySegment.y == y)) {
                throw new IllegalArgumentException("Invalid food position");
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