
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT);  // no-op since default RIGHT
        game.move();
        game.changeDirection(Direction.UP);    // change to UP
        game.move();
        game.changeDirection(Direction.DOWN);  // change to DOWN
        game.move();
        game.changeDirection(Direction.RIGHT);  // change to RIGHT
        game.setFoodPosition(4, 2);
        game.move();
        game.move();
        game.reset();
        game.changeDirection(Direction.RIGHT);  // no-op since default RIGHT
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
            this.body.add(new Point(cx, cy));
            this.body.add(new Point(cx - 1, cy));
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
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
        }

        public Point getHeadPosition() {
            if (!body.isEmpty()) {
                return body.peekFirst();
            }
            return null;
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
            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition(head);

            // Check for wall collision
            if (nextHead.x < 0 || nextHead.x >= width || nextHead.y < 0 || nextHead.y >= height) {
                gameOver = true;
                return;
            }

            // Check for self collision
            if (body.contains(nextHead)) {
                gameOver = true;
                return;
            }

            // Add new head
            body.addFirst(nextHead);

            // If food is eaten, increment score and increase snake length
            if (food != null && food.equals(nextHead)) {
                score++;
                food = null;
            } else {
                body.removeLast(); // Move snake forward without eating
            }
        }

        private Point getNextHeadPosition(Point head) {
            int x = head.x;
            int y = head.y;
            switch (direction) {
                case UP:
                    y--;
                    break;
                case DOWN:
                    y++;
                    break;
                case LEFT:
                    x--;
                    break;
                case RIGHT:
                    x++;
                    break;
                default:
                    throw new IllegalStateException("Invalid direction");
            }
            return new Point(x, y);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            if (body.stream().anyMatch(segment -> segment.x == x && segment.y == y)) {
                throw new IllegalArgumentException("Food position is occupied by the snake body");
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