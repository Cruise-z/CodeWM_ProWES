import java.util.Deque;
import java.util.LinkedList;
import java.awt.Point;

public class Main {

    public static class SnakeGame {
        public final static class Point {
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
                Point that = (Point) o;
                return x == that.x && y == that.y;
            }

            @Override
            public int hashCode() {
                return Objects.hash(x, y);
            }
        }

        public enum Direction {
            UP, DOWN, LEFT, RIGHT;

            public Direction getOpposite() {
                switch (this) {
                    case UP:
                        return DOWN;
                    case DOWN:
                        return UP;
                    case LEFT:
                        return RIGHT;
                    case RIGHT:
                        return LEFT;
                }
                return null; // unreachable code
            }
        }

        private final int width;
        private final int height;
        private final Deque<Point> body = new LinkedList<>();
        private Direction direction = Direction.RIGHT;
        private Point food = null;
        private int score = 0;
        private boolean gameOver = false;

        public SnakeGame(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Grid width and height must be positive");
            }
            this.width = width;
            this.height = height;
            initializeGame();
        }

        public void reset() {
            initializeGame();
        }

        public Point getHeadPosition() {
            return !body.isEmpty() ? body.peekLast() : null;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (this.direction.getOpposite() != direction) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point headPosition = getHeadPosition();
            Point newHeadPosition;

            if (headPosition == null) {
                return; // Should be valid state
            }

            // Calculate new head position based on current direction
            if (this.direction.equals(Direction.UP)) {
                newHeadPosition = new Point(headPosition.x, headPosition.y - 1);
            } else if (this.direction.equals(Direction.DOWN)) {
                newHeadPosition = new Point(headPosition.x, headPosition.y + 1);
            } else if (this.direction.equals(Direction.LEFT)) {
                newHeadPosition = new Point(headPosition.x - 1, headPosition.y);
            } else { // RIGHT
                newHeadPosition = new Point(headPosition.x + 1, headPosition.y);
            }

            // Wall collision
            if (newHeadPosition.x >= width || newHeadPosition.x < 0 ||
                newHeadPosition.y >= height || newHeadPosition.y < 0) {
                gameOver = true;
                return;
            }

            // Self-collision
            if (body.contains(newHeadPosition) && newHeadPosition.x != food.x || newHeadPosition.y != food.y) {
                gameOver = true;
                return;
            }

            // Consume food if applicable
            if (newHeadPosition.x == food.x && newHeadPosition.y == food.y) {
                body.addLast(food);
                body.addLast(food);
                this.score += 1;  // Increment the score
                this.food = null;  // Reset or consume the food, you can place new one if needed
            } else {
                // Normal snake movement
                body.addLast(newHeadPosition);
                body.pollFirst();  // Shift the snake body by removing the tail
            }
        }

        public int getSnakeLength() {
            return body.size();
        }

        public void setFoodPosition(int x, int y) {
            if (x >= width || y >= height || body.stream().anyMatch(p -> p.equals(new Point(x, y)))) {
                throw new IllegalArgumentException("Invalid food position");
            } else {
                this.food = new Point(x, y);
            }
        }

        private void initializeGame() {
            score = 0;
            body.clear();
            body.add(new Point(width / 2 - 1, height / 2));
            body.add(new Point(width / 2, height / 2));

            direction = Direction.RIGHT;
            food = null;
            gameOver = false;
        }
    }


    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        
        snakeGame.setFoodPosition(3, 2);
        
        snakeGame.move();
        snakeGame.changeDirection(SnakeGame.Direction.LEFT); // No-op
        
        snakeGame.move();
        snakeGame.move();
        
        System.out.println(snakeGame.getHeadPosition()); // Should print something like Point[x=3,y=2]
        System.out.println(snakeGame.getSnakeLength()); // Should print 3
        System.out.println(snakeGame.getScore()); // Should print 1
        
        snakeGame.reset();
        
        System.out.println(snakeGame.getHeadPosition()); // Should print something like Point[x=3,y=2]
        System.out.println(snakeGame.getSnakeLength()); // Should print 2
        System.out.println(snakeGame.getScore()); // Should print 0        
    }
}