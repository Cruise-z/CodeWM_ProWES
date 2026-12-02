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
        assert game.getScore() == 0 : "Score is not reset correctly";
        assert game.getSnakeLength() == 2 : "Snake length is not reset correctly";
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
            int centerX = width / 2;
            int centerY = height / 2;
            body.addFirst(new Point(centerX, centerY));
            body.addFirst(new Point(centerX - 1, centerY));
        }

        public void reset() {
            body.clear();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            int centerX = width / 2;
            int centerY = height / 2;
            body.addFirst(new Point(centerX, centerY));
            body.addFirst(new Point(centerX - 1, centerY));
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
            if (this.direction != direction && !oppositeDirections(this.direction, direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextHeadPosition(head);

            if (isOutOfBounds(newHead) || isSelfCollision(newHead)) {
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
            Point foodPosition = new Point(x, y);
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(foodPosition)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = foodPosition;
        }

        public int getSnakeLength() {
            return body.size();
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
            }
            return new Point(x, y);
        }

        private boolean isOutOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            return body.contains(point);
        }

        private boolean oppositeDirections(Direction dir1, Direction dir2) {
            return (dir1 == Direction.UP && dir2 == Direction.DOWN) ||
                   (dir1 == Direction.DOWN && dir2 == Direction.UP) ||
                   (dir1 == Direction.LEFT && dir2 == Direction.RIGHT) ||
                   (dir1 == Direction.RIGHT && dir2 == Direction.LEFT);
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
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }
}