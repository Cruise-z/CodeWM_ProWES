import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    public static void main(String[] args) {
        // Demonstration of the snake game
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        snakeGame.changeDirection(Direction.LEFT); // Should be ignored
        snakeGame.move();
        snakeGame.move();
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
            this.score = 0;
            this.gameOver = false;
            initializeGame();
        }

        public void reset() {
            body.clear();
            score = 0;
            gameOver = false;
            initializeGame();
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return; // Ignore immediate reversal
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

            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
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

        private void initializeGame() {
            int startX = width / 2;
            int startY = height / 2;
            body.addFirst(new Point(startX, startY));
            body.addFirst(new Point(startX - 1, startY));
            direction = Direction.RIGHT;
        }

        private boolean isWallCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            return body.contains(point);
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
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}