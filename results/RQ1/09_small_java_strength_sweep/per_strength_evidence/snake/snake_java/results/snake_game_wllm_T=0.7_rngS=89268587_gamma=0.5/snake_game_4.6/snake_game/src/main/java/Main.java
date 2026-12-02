
import java.util.Deque;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        // Perform some deterministic moves as a demo
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move();
        // Additional deterministic moves can be added here if needed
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
            initGame();
        }

        private void initGame() {
            body = new LinkedList<>();
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
            food = null;
        }

        public void reset() {
            initGame();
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

        private boolean isOppositeDirection(Direction d1, Direction d2) {
            return (d1 == Direction.UP && d2 == Direction.DOWN) ||
                   (d1 == Direction.DOWN && d2 == Direction.UP) ||
                   (d1 == Direction.LEFT && d2 == Direction.RIGHT) ||
                   (d1 == Direction.RIGHT && d2 == Direction.LEFT);
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition(head);

            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }

            if (isFoodPosition(nextHead)) {
                score++;
                body.addFirst(nextHead);
                food = null; // Consume food
            } else {
                body.addFirst(nextHead);
                body.removeLast();
            }
        }

        private boolean isCollision(Point head) {
            return isOut_ofBounds(head) || isSelfCollision(head);
        }

        private boolean isOut_ofBounds(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point segment : body) {
                if (head.x == segment.x && head.y == segment.y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isFoodPosition(Point head) {
            return food != null && head.x == food.x && head.y == food.y;
        }

        private Point getNextHeadPosition(Point head) {
            switch (direction) {
                case RIGHT:
                    return new Point(head.x + 1, head.y);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                default:
                    return head; // This should never happen
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of grid bounds");
            }
            for (Point segment : body) {
                if (x == segment.x && y == segment.y) {
                    throw new IllegalArgumentException("Food position occupied by snake");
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
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}