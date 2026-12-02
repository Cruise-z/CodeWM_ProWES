import java.awt.Point;
import java.util.Deque;
import java.util.ArrayDeque;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.changeDirection(Direction.LEFT); // No-op since it's opposite to current direction
        snakeGame.move(); // Move to (0, 0)
    }

    public static class SnakeGame {
        private final Deque<Point> body = new ArrayDeque<>();
        private final Point food;
        private final int width;
        private final int height;
        private Direction direction;
        private int score;
        private boolean gameOver;

        public SnakeGame(int width, int height) {
            this.width = width;
            this.height = height;
            reset();
            this.food = new Point(0, 0);
            this.gameOver = false;
            this.score = 0;
            setInitialBody();
        }

        private void setInitialBody() {
            body.clear();
            body.addFirst(new Point(getCenterX(), getCenterY()));
            body.addFirst(new Point(getCenterX() - 1, getCenterY()));
        }

        private int getCenterX() {
            return width / 2;
        }

        private int getCenterY() {
            return height / 2;
        }

        public void reset() {
            setInitialBody();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food.x = 0; // No food initially
            this.food.y = 0; // No food initially
        }

        public Main.Point getHeadPosition() {
            if (!body.isEmpty()) {
                Point head = body.peekFirst();
                return new Main.Point(head.x, head.y); // Immutable copy
            } else {
                throw new IllegalStateException("Snake body should always have elements");
            }
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public int getSnakeLength() {
            return body.size();
        }

        public void setFoodPosition(int x, int y) {
            if (!isValidPosition(x, y) || contains(x, y)) {
                throw new IllegalArgumentException("(x,y) is either outside the grid bounds or already occupied by the snake.");
            } else {
                this.food.x = x;
                this.food.y = y;
            }
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && y >= 0 && x < width && y < height;
        }

        private boolean contains(int x, int y) {
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) return true;
            }
            return false;
        }

        public Main.Direction getCurrentDirection() {
            return direction;
        }

        public void changeDirection(Direction direction) {
            if (!opposite(this.direction, direction)) {
                this.direction = direction;
            }
            // No-op if the provided direction is the current direction or the opposite of the current
        }

        private boolean opposite(Direction a, Direction b) {
            if (a == Direction.UP) return (b == Direction.DOWN);
            if (a == Direction.DOWN) return (b == Direction.UP);
            if (a == Direction.LEFT) return (b == Direction.RIGHT);
            if (a == Direction.RIGHT) return (b == Direction.LEFT);
            throw new IllegalStateException(); // Unreachable code, for robustness purposes
        }

        public void move() {
            if (!gameOver && !body.isEmpty()) {
                Point head = body.peekFirst();
                Point nextHead = getNextHead(head);

                if (!isValidPosition(nextHead.x, nextHead.y) ||
                    contains(nextHead.x, nextHead.y)) {
                    gameOver = true; // Wall or self collision
                    return;
                }

                if (nextHead.equals(this.food)) {
                    score++; // Food consumed
                    this.body.addFirst(nextHead); // Increase length
                    this.setFoodPosition(0, 0); // Remove food from board, will not be valid anymore
                } else { // Normal movement
                    this.body.addFirst(nextHead); // Move forward, increase one length
                    this.body.pollLast(); // Decrease from tail, maintaining size
                }
            }
            // No-op if the game is already over
        }

        private Point getNextHead(Point currentHead) {
            Point nextHead = new Point(currentHead);

            if (this.direction == Direction.RIGHT)
                nextHead.x += 1;
            else if (this.direction == Direction.LEFT)
                nextHead.x -= 1;
            else if (this.direction == Direction.UP)
                nextHead.y -= 1;
            else if (this.direction == Direction.DOWN)
                nextHead.y += 1;
            else
                throw new IllegalStateException(); // Unreachable code, for robustness purposes

            return nextHead;
        }
    }

    public static enum Direction { UP, DOWN, LEFT, RIGHT; }

    public static class Point {  // Immutable point object for coordinates
        public final int x, y;

        public Point(int x, int y) { this.x = x; this.y = y; }

        @Override
        public int hashCode() { return (this.x * 31) ^ this.y; }

        @Override
        public String toString() { return "[" + this.x + "," + this.y + "]"; }

        @Override
        public boolean equals(Object obj) { return obj instanceof Main.Point &&
                                             (this.x == ((Main.Point)obj).x && this.y == ((Main.Point)obj).y); }

    }
}