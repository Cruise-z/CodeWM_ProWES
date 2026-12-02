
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
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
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
        private static final int INITIAL_X = 4; // 4 for width=5
        private static final int INITIAL_Y = 4; // 4 for height=5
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
            initBody(INITIAL_X / 2, INITIAL_Y / 2, INITIAL_LENGTH);
            this.direction = DEFAULT_DIRECTION;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            initBody(INITIAL_X / 2, INITIAL_Y / 2, INITIAL_LENGTH);
            this.direction = DEFAULT_DIRECTION;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Point getHeadPosition() {
            return body.peekFirst(); // Peek the head without removing
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction newDirection) {
            if (isOpposite(newDirection, this.direction)) {
                // Ignore immediate reversals
            } else {
                this.direction = newDirection;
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
            
            if (isCollision(head)) {
                gameOver = true;
            } else if (isFood(head)) {
                // Eat the food
                score += 1;
                // Grow by keeping the tail
                body.addFirst(head);
                this.food = null; // Food consumed
            } else {
                // Simply move the body and remove the tail
                body.addFirst(head);
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Invalid food position: out of bounds");
            }
            for (Point p : body) {
                if (p.x == x && p.y == y) {
                    throw new IllegalArgumentException("Invalid food position: on snake's body");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        // Helpers
        
        private boolean isOpposite(Direction dir1, Direction dir2) {
            switch (dir1) {
                case UP:
                    return dir2 == Direction.DOWN;
                case DOWN:
                    return dir2 == Direction.UP;
                case LEFT:
                    return dir2 == Direction.RIGHT;
                case RIGHT:
                default:
                    return dir2 == Direction.LEFT;
            }
        }

        private boolean isCollision(Point head) {
            // Check collision with walls
            if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
                return true;
            }
            
            // Check collision with body
            for (Point p : body) {
                if (p.x == head.x && p.y == head.y) {
                    return true;
                }
            }
            
            return false;
        }

        private boolean isFood(Point head) {
            return this.food != null && this.food.x == head.x && this.food.y == head.y;
        }

        private void initBody(int centerX, int centerY, int length) {
            for (int offset = length - 1; offset >= 0; offset--) { // Grow right (default start direction RIGHT)
                Point segment = new Point(centerX - offset, centerY);  
                this.body.offerFirst(segment);                    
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
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}