
import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static class SnakeGame {
        private static final int INITIAL_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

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
            this.direction = DEFAULT_DIRECTION;
            this.score = 0;
            this.gameOver = false;
            initBody();
        }

        private void initBody() {
            int cx = width / 2;
            int cy = height / 2;
            for (int i = 0; i < INITIAL_LENGTH; i++) {
                this.body.addFirst(new Point(cx - i, cy));
            }
        }

        public void reset() {
            this.body.clear();
            initBody();
            this.direction = DEFAULT_DIRECTION;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Point getHeadPosition() {
            return this.body.peekFirst();
        }

        public int getScore() {
            return this.score;
        }

        public boolean isGameOver() {
            return this.gameOver;
        }

        public void changeDirection(Direction direction) {
            if (isOpposite(this.direction, direction)) {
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
            if (this.gameOver) {
                return;
            }

            Point head = this.getHeadPosition();
            Point newHead = new Point(0, 0);

            switch (this.direction) {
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

            if (isOutOfBound(newHead) || isSelfCollision(newHead)) {
                this.gameOver = true;
            } else if (isFoodFound(newHead)) {
                this.score++;
                this.body.offerFirst(newHead); // Grow snake
            } else {
                this.body.offerFirst(newHead); // Advance head
                this.body.pollLast();       // Remove tail
            }
        }

        private boolean isOutOfBound(Point head) {
            return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point segment : this.body) {
                if (segment.equals(head)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isFoodFound(Point head) {
            return this.food != null && this.food.equals(head);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position: out of bounds");
            }
            for (Point segment : this.body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Invalid food position: food would overlap a segment");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return this.body.size();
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
            return this.x == point.x && this.y == point.y;
        }

        @Override
        public int hashCode() {
            int result = this.x;
            result = 31 * result + this.y;
            return result;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        // Simple demo: Create a 5x5 snake game, set food at (3,2), then perform some moves.
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.LEFT);
        snakeGame.changeDirection(Direction.DOWN); // This will be ignored, snake will move right.
        snakeGame.setFoodPosition(3, 2);

        // Move the snake a few times.
        for (int i = 0; i < 4; i++) {
            snakeGame.move();
            System.out.println(
                "Move: " + i + 
                ", Head Position: " + snakeGame.getHeadPosition() +
                ", Score: " + snakeGame.getScore() +
                ", Snake Length: " + snakeGame.getSnakeLength() +
                ", Game Over: " + snakeGame.isGameOver()
            );
        }
    }
}