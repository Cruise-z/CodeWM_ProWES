import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    public static void main(String[] args) {
        // Create a new SnakeGame instance with a 5x5 grid
        SnakeGame game = new SnakeGame(5, 5);
        
        // Perform a few deterministic moves
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move(); // Move head to (3, 2)
        game.setFoodPosition(4, 2); // Place food at (4, 2)
        game.move(); // Move head to (4, 2), consume food, increase score and length

        // Verify the final state
        assert game.getHeadPosition().equals(new Point(4, 2)) : "Head position is incorrect";
        assert game.getScore() == 1 : "Score is incorrect";
        assert !game.isGameOver() : "Game should not be over";
        assert game.getSnakeLength() == 3 : "Snake length is incorrect";

        // Reset the game
        game.reset();
        assert game.getScore() == 0 : "Score should reset to 0";
        assert game.getSnakeLength() == 2 : "Snake length should reset to 2";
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
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            reset();
        }

        public void reset() {
            body.clear();
            int centerX = width / 2;
            int centerY = height / 2;
            body.addFirst(new Point(centerX, centerY));
            body.addLast(new Point(centerX - 1, centerY));
            food = null;
            score = 0;
            gameOver = false;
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
            if (this.direction == Direction.UP && direction != Direction.DOWN ||
                this.direction == Direction.DOWN && direction != Direction.UP ||
                this.direction == Direction.LEFT && direction != Direction.RIGHT ||
                this.direction == Direction.RIGHT && direction != Direction.LEFT) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = calculateNextHead(head);

            if (isWallCollision(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            if (nextHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
            }

            body.addFirst(nextHead);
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

        private Point calculateNextHead(Point head) {
            int nextX = head.x;
            int nextY = head.y;

            switch (direction) {
                case UP:
                    nextY--;
                    break;
                case DOWN:
                    nextY++;
                    break;
                case LEFT:
                    nextX--;
                    break;
                case RIGHT:
                    nextX++;
                    break;
            }

            return new Point(nextX, nextY);
        }

        private boolean isWallCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            return body.contains(point);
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
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Point point = (Point) obj;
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