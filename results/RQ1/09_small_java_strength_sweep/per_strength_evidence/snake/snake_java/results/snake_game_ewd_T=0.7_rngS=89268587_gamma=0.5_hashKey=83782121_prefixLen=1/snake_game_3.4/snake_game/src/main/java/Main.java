import java.util.ArrayDeque;
import java.util.Deque;

class Main {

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
            return Objects.hash(x, y);
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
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
            initializeGame();
        }

        private void initializeGame() {
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
            body.clear();
            int startX = width / 2;
            int startY = height / 2;
            body.addFirst(new Point(startX, startY));
            body.addLast(new Point(startX - 1, startY));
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
            if (isOppositeDirection(this.direction, direction)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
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

        private boolean isCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height || body.contains(point);
        }

        private boolean isOppositeDirection(Direction currentDirection, Direction requestedDirection) {
            return (currentDirection == Direction.UP && requestedDirection == Direction.DOWN)
                    || (currentDirection == Direction.DOWN && requestedDirection == Direction.UP)
                    || (currentDirection == Direction.LEFT && requestedDirection == Direction.RIGHT)
                    || (currentDirection == Direction.RIGHT && requestedDirection == Direction.LEFT);
        }
    }

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT);
        snakeGame.move();
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        snakeGame.move();
    }
}