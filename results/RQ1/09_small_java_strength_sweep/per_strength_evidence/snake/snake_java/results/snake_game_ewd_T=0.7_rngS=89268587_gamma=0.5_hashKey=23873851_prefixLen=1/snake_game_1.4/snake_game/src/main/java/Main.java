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
            int cx = width / 2;
            int cy = height / 2;
            this.body.addFirst(new Point(cx, cy)); // Head
            this.body.addFirst(new Point(cx - 1, cy)); // Tail
        }

        public void reset() {
            this.body.clear();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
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
            if (this.direction != direction.opposite()) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = getNextHeadPosition();

            if (isOutOfBounds(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
            }
        }

        private Point getNextHeadPosition() {
            Point head = getHeadPosition();
            switch (direction) {
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case RIGHT:
                    return new Point(head.x + 1, head.y);
                default:
                    throw new IllegalStateException("Unexpected direction");
            }
        }

        private boolean isOutOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            Point foodPosition = new Point(x, y);
            if (isOutOfBounds(foodPosition) || body.contains(foodPosition)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = foodPosition;
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;

        public Direction opposite() {
            switch (this) {
                case UP:
                    return DOWN;
                case DOWN:
                    return UP;
                case LEFT:
                    return RIGHT;
                case RIGHT:
                    return LEFT;
                default:
                    throw new IllegalStateException("Unexpected direction");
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