
import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    public static void main(String[] args) {
        // Create a small demo SnakeGame
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        // Perform deterministic moves
        snakeGame.changeDirection(Main.Direction.RIGHT); // No-op since default is RIGHT
        snakeGame.move(); // Move right
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move down
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move left
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move up

        // Place some food for consumption
        snakeGame.setFoodPosition(2, 4);

        // Consume food
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); 

        // Print out final game state details to aid visual verification
        System.out.println("Score: " + snakeGame.getScore());
        System.out.println("Snake Length: " + snakeGame.getSnakeLength());
        System.out.println("Head Position: (" + snakeGame.getHeadPosition().x + ", " + snakeGame.getHeadPosition().y + ")");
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
            score = 0;
            gameOver = false;
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addLast(new Point(cx - 1, cy));
            food = null;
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                // Ignore immediate reversals
            } else {
                this.direction = direction;
            }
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

            // Check for wall collision
            if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
                gameOver = true;
                return;
            }

            // Check for self collision
            for (Point segment : body) {
                if (segment.equals(head)) {
                    gameOver = true;
                    return;
                }
            }

            // Check for food consumption
            if (food != null && food.equals(head)) {
                score++;
                food = null; // Clear food after consumption
            } else {
                // No food was consumed, so remove the tail
                body.removeLast();
            }

            // Always add the new head position
            body.addFirst(head);
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position: out of bounds");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Invalid food position: overlaps with snake");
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
            return this.x == point.x && this.y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}