
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Example demo game session
        SnakeGame game = new SnakeGame(5, 5);
        game.move(); // move snake to right (default direction)
        game.setFoodPosition(3, 2);
        game.move(); // move snake to right (eat food at (3,2))
        game.changeDirection(Direction.DOWN);
        game.move(); // move snake down
        // No IO or side effects, return normally
    }

    public static class SnakeGame {
        private static final int DEFAULT_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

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
            init();
        }

        private void init() {
            gameOver = false;
            score = 0;
            direction = DEFAULT_DIRECTION;
            setInitialBodyPositions();
            food = null;
        }

        private void setInitialBodyPositions() {
            body = new ArrayDeque<>();
            int midX = width / 2;
            int midY = height / 2;
            body.addFirst(new Point(midX, midY));
            body.addLast(new Point(midX - 1, midY));
        }

        public void reset() {
            init();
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
            if (isOpposite(currentDirection, direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOpposite(Direction dir1, Direction dir2) {
            switch (dir1) {
                case UP:
                    return dir2 == Direction.DOWN;
                case DOWN:
                    return dir2 == Direction.UP;
                case LEFT:
                    return dir2 == Direction.RIGHT;
                case RIGHT:
                    return dir2 == Direction.LEFT;
            }
            return false;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = new Point(getHeadPosition().x, getHeadPosition().y);
            switch (direction) {
                case UP:
                    head.y--;
                    break;
                case DOWN:
                    head.y++;
                    break;
                case LEFT:
                    head.x--;
                    break;
                case RIGHT:
                    head.x++;
                    break;
            }

            if (isCollision(head)) {
                gameOver = true;
                return;
            }

            body.addFirst(head);
            if (isFood(head)) {
                score++;
            } else {
                body.removeLast();
            }
        }

        private boolean isCollision(Point head) {
            for (Point segment : body) {
                if (segment.equals(head)) {
                    return true;
                }
            }
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isFood(Point head) {
            return food != null && food.equals(head);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position outside the grid");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Food position conflicts with snake's body");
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
            return 31 * x + y;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}