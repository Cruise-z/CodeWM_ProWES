import java.util.Deque;
import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        
        snakeGame.move();
        snakeGame.getHeadPosition(); // Should be (2, 3)
        
        snakeGame.setFoodPosition(3, 3);
        snakeGame.move();
        snakeGame.getHeadPosition(); // Should be (2, 4)
        
        snakeGame.setFoodPosition(3, 5);
        snakeGame.changeDirection(Direction.UP);
        snakeGame.move();
        snakeGame.getHeadPosition(); // Should be (2, 5)
        
        snakeGame.setFoodPosition(3, 5);
        snakeGame.setFoodPosition(3, 5); // Should overwrite previous food position
        
        snakeGame.reset();
        snakeGame.getHeadPosition(); // Should be (2, 2)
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
            this.body = new LinkedList<>();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            initializeSnakeBody();
        }

        public void reset() {
            body.clear();
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
            initializeSnakeBody();
        }

        private void initializeSnakeBody() {
            int startX = width / 2;
            int startY = height / 2;
            body.add(new Point(startX, startY));
            body.add(new Point(startX - 1, startY));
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextPosition = null;

            switch (direction) {
                case UP:
                    nextPosition = new Point(head.getX(), head.getY() - 1);
                    break;
                case DOWN:
                    nextPosition = new Point(head.getX(), head.getY() + 1);
                    break;
                case LEFT:
                    nextPosition = new Point(head.getX() - 1, head.getY());
                    break;
                case RIGHT:
                    nextPosition = new Point(head.getX() + 1, head.getY());
                    break;
            }

            if (isWallCollision(nextPosition) || isSelfCollision(nextPosition)) {
                gameOver = true;
                return;
            }

            body.add(nextPosition);

            if (isOnFood(nextPosition)) {
                score++;
                setFoodPosition(0, 0); // Placeholder, actual logic for placing food should be here
            } else {
                body.pollFirst(); // Shift body
            }
        }

        private boolean isOnFood(Point point) {
            return point.equals(food);
        }

        private void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean isWallCollision(Point point) {
            return point.getX() < 0 || point.getX() >= width || point.getY() < 0 || point.getY() >= height;
        }

        private boolean isSelfCollision(Point point) {
            return body.stream().anyMatch(bodySegment -> bodySegment.equals(point));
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
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point)) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}