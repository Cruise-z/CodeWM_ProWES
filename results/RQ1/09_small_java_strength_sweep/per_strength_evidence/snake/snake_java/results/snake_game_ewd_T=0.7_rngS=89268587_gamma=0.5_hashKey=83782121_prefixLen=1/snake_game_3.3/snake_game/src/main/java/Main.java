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
            int cx = width / 2;
            int cy = height / 2;
            body.addLast(new Point(cx, cy));
            body.addLast(new Point(cx - 1, cy));
        }

        public void reset() {
            body.clear();
            initializeGame();
        }

        public Point getHeadPosition() {
            return body.peekLast();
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

        private boolean isOppositeDirection(Direction current, Direction next) {
            return (current == Direction.UP && next == Direction.DOWN) ||
                   (current == Direction.DOWN && next == Direction.UP) ||
                   (current == Direction.LEFT && next == Direction.RIGHT) ||
                   (current == Direction.RIGHT && next == Direction.LEFT);
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point newHead = getNewHead(head);

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addLast(newHead);
            if (newHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.pollFirst();
            }
        }

        private Point getNewHead(Point head) {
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
                    throw new IllegalStateException("Unexpected direction: " + direction);
            }
        }

        private boolean isCollision(Point point) {
            return isOutOfBound(point) || body.contains(point);
        }

        private boolean isOutOfBound(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        public void setFoodPosition(int x, int y) {
            Point newFood = new Point(x, y);
            if (!isValidFoodPosition(newFood)) {
                throw new IllegalArgumentException("Invalid food position: " + newFood);
            }
            food = newFood;
        }

        private boolean isValidFoodPosition(Point point) {
            return !body.contains(point) && point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT);
        game.move();
        game.setFoodPosition(3, 2);
        game.move();
        game.move();
    }
}