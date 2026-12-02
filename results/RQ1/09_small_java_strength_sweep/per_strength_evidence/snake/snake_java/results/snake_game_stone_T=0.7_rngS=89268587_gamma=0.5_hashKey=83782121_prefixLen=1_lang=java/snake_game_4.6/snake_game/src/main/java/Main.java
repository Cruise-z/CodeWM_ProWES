import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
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
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.body = new LinkedList<>();
            int startX = width / 2;
            int startY = height / 2;
            this.body.add(new Point(startX, startY));
            this.body.add(new Point(startX - 1, startY));
            this.food = null;
        }

        public Point getHeadPosition() {
            return !body.isEmpty() ? body.peek() : null;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (this.direction != getOppositeDirection(direction)) {
                this.direction = direction;
            }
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

            body.addFirst(newHead);
            if (newHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (isWithinBounds(new Point(x, y)) && !body.contains(new Point(x, y))) {
                this.food = new Point(x, y);
            } else {
                throw new IllegalArgumentException("Invalid food position");
            }
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point getNewHead(Point currentHead) {
            int newHeadX = currentHead.x;
            int newHeadY = currentHead.y;

            switch (direction) {
                case UP:
                    newHeadY = currentHead.y - 1;
                    break;
                case DOWN:
                    newHeadY = currentHead.y + 1;
                    break;
                case LEFT:
                    newHeadX = currentHead.x - 1;
                    break;
                case RIGHT:
                    newHeadX = currentHead.x + 1;
                    break;
            }

            return new Point(newHeadX, newHeadY);
        }

        private boolean isCollision(Point newHead) {
            return !isWithinBounds(newHead) || body.contains(newHead);
        }

        private boolean isWithinBounds(Point point) {
            return point.x >= 0 && point.y >= 0 && point.x < width && point.y < height;
        }

        private Direction getOppositeDirection(Direction direction) {
            switch (direction) {
                case UP:
                    return Direction.DOWN;
                case DOWN:
                    return Direction.UP;
                case LEFT:
                    return Direction.RIGHT;
                case RIGHT:
                    return Direction.LEFT;
                default:
                    return null;
            }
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

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}