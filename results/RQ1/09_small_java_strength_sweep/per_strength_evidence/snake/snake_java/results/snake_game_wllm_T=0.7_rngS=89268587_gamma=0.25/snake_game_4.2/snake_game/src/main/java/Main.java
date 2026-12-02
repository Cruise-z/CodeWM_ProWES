
import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        // Perform deterministic moves
        snakeGame.changeDirection(Main.Direction.RIGHT); // No-op since default is RIGHT
        snakeGame.move(); // Move right (2,2) -> (3,2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move up (3,2) -> (3,1)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move left (3,1) -> (2,1)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move down (2,1) -> (2,2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.move(); // Eat food at (2,2) -> (3,2); Score: 1, Length: 3
        
        // Check the state
        Main.Point headPosition = snakeGame.getHeadPosition();
        int score = snakeGame.getScore();
        boolean isGameOver = snakeGame.isGameOver();
        int snakeLength = snakeGame.getSnakeLength();
        
        // No assertions or external IO in this demo; just demonstrate moves and getters working
    }

    public static class SnakeGame {
        private static final int INITIAL_LENGTH = 2;
        private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;
        private static final int INITIAL_FOOD_X = -1;
        private static final int INITIAL_FOOD_Y = -1;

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

        private void init() {
            this.direction = DEFAULT_DIRECTION;
            this.score = 0;
            this.gameOver = false;
            this.body = new LinkedList<>();
            int cx = this.width / 2;
            int cy = this.height / 2;
            this.body.add(new Point(cx, cy));
            this.body.add(new Point(cx - 1, cy));
            this.food = new Point(INITIAL_FOOD_X, INITIAL_FOOD_Y);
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

        public void changeDirection(Direction newDirection) {
            if ((this.direction == Direction.UP && newDirection == Direction.DOWN) ||
                (this.direction == Direction.DOWN && newDirection == Direction.UP) ||
                (this.direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && newDirection == Direction.LEFT)) {
                // Ignore immediate reversals
            } else {
                this.direction = newDirection;
            }
        }

        public void move() {
            if (this.gameOver) {
                return;
            }

            Point head = this.getHeadPosition();
            Point nextHead = new Point(0, 0);

            switch (this.direction) {
                case UP:
                    nextHead = new Point(head.x, head.y - 1);
                    break;
                case DOWN:
                    nextHead = new Point(head.x, head.y + 1);
                    break;
                case LEFT:
                    nextHead = new Point(head.x - 1, head.y);
                    break;
                case RIGHT:
                    nextHead = new Point(head.x + 1, head.y);
                    break;
            }

            if (isOutOfBound(nextHead) || isSelfCollision(nextHead)) {
                this.gameOver = true;
            } else if (isFoodPosition(nextHead)) {
                this.score++;
                this.body.offerFirst(nextHead); // Grow snake
            } else {
                this.body.offerFirst(nextHead); // Advance head
                this.body.pollLast(); // Remove tail
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= this.width || y < 0 || y >= this.height || isOccupied(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position: out of bounds or snake occupies");
            }
            this.food = new Point(x, y);
        }

        private boolean isOutOfBound(Point p) {
            return p.x < 0 || p.y < 0 || p.x >= this.width || p.y >= this.height;
        }

        private boolean isSelfCollision(Point head) {
            for (Point p : this.body) {
                if (p.x == head.x && p.y == head.y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isFoodPosition(Point head) {
            return head.x == food.x && head.y == food.y;
        }

        private boolean isOccupied(Point p) {
            for (Point s : this.body) {
                if (s.x == p.x && s.y == p.y) {
                    return true;
                }
            }
            return false;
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
            if (!(obj instanceof Point)) return false;
            Point p = (Point) obj;
            return this.x == p.x && this.y == p.y;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(x * widthFactor() + y);
        }

        // Simple hash factor that is unlikely to collide, assuming typical grid size limits.
        // This avoids the need for importing additional classes.
        // It is sufficient for use cases defined, assuming typical and realistic snake grid dimensions.
        // This avoids the need for importing additional classes.
        // It is sufficient for use cases defined, assuming typical and realistic snake grid dimensions.
        private static int widthFactor() {
            return 65536;
        }

        @Override
        public String toString() {
            return "(" + x + "," + y + ")";
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}