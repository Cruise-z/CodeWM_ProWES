
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);
        // Perform a few deterministic moves
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move(); // Advance head from (2,2) to (3,2)
        game.setFoodPosition(4, 2); // Place food at (4,2)
        game.move(); // Advance head from (3,2) to (4,2), consume food at (4,2)
        // Main exits naturally returning to terminal or calling environment without side effects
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
            if (isOpposite(this.direction, direction)) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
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

            if (isSameAs(head, food)) {
                score++;
                food = null; // Food consumed and cleared
            } else {
                body.removeLast(); // No food was found on head collision so we remove the body last element as the body grows with eating food only
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position outside the grid");
            }
            for (Point segment : body) {
                if (isSameAs(segment, new Point(x, y))) {
                    throw new IllegalArgumentException("Food position already occupied by the snake's body");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private void init() {
            score = 0;
            gameOver = false;
            direction = DEFAULT_DIRECTION;
            body = new ArrayDeque<>();
            int midX = width / 2;
            int midY = height / 2;
            body.addFirst(new Point(midX, midY));
            body.addFirst(new Point(midX - 1, midY));
            food = null;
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

        private boolean isCollision(Point head) {
            for (Point segment : body) {
                if (isSameAs(head, segment)) {
                    return true; // Self Collision
                }
            }
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height; // Wall Collision
        }

        private boolean isSameAs(Point p1, Point p2) {
            return p1.x == p2.x && p1.y == p2.y;
        }
    }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}