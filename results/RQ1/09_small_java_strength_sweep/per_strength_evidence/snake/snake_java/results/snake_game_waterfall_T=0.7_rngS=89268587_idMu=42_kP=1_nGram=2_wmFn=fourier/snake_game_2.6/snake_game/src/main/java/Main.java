import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a demo SnakeGame
        SnakeGame game = new SnakeGame(5, 5);

        // Perform a few deterministic moves
        game.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        game.move(); // Move right
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Move right onto food, score should increase, length should grow

        // Reset game to initial state
        game.reset();

        // More moves to demonstrate different scenarios
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Move right
        game.move(); // Move right again
        game.move(); // Move right again, should hit the wall and game over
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
            this.score = 0;
            this.gameOver = false;
            this.direction = Direction.RIGHT;

            int cx = width / 2;
            int cy = height / 2;
            this.body = new ArrayDeque<>();
            this.body.addFirst(new Point(cx, cy)); // Head
            this.body.addFirst(new Point(cx - 1, cy)); // Tail
            this.food = null;
        }

        public void reset() {
            this.score = 0;
            this.gameOver = false;
            this.direction = Direction.RIGHT;
            this.body.clear();
            int cx = width / 2;
            int cy = height / 2;
            this.body.addFirst(new Point(cx, cy)); // Head
            this.body.addFirst(new Point(cx - 1, cy)); // Tail
            this.food = null;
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
            if (this.direction == Direction.UP && direction == Direction.DOWN ||
                this.direction == Direction.DOWN && direction == Direction.UP ||
                this.direction == Direction.LEFT && direction == Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction == Direction.LEFT) {
                return; // Ignore immediate reversal
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = new Point(head.x, head.y);

            switch (direction) {
                case UP:
                    nextHead.y--;
                    break;
                case DOWN:
                    nextHead.y++;
                    break;
                case LEFT:
                    nextHead.x--;
                    break;
                case RIGHT:
                    nextHead.x++;
                    break;
            }

            if (nextHead.x < 0 || nextHead.x >= width || nextHead.y < 0 || nextHead.y >= height) {
                gameOver = true;
                return; // Wall collision
            }

            if (body.contains(nextHead)) {
                gameOver = true;
                return; // Self collision
            }

            body.addFirst(nextHead);
            if (nextHead.equals(food)) {
                score++;
                food = null; // Consume food
            } else {
                body.removeLast(); // Move, no food consumed
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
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
}