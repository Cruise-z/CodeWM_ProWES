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
        snakeGame.setFoodPosition(2, 5);
        
        snakeGame.setFoodPosition(1, 5);
        
        snakeGame.setFoodPosition(1, 5);
        
        snakeGame.setFoodPosition(1, 5);
        
        snakeGame.setFoodPosition(1, 5);
        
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
            initializeGame();
        }

        private void initializeGame() {
            this.body = new LinkedList<>();
            int startX = width / 2;
            int startY = height / 2;
            this.body.add(new Point(startX, startY));
            this.body.add(new Point(startX - 1, startY));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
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
            if (this.direction == direction || (this.direction == Direction.UP && direction == Direction.DOWN) ||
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
            Point newHead = null;

            switch (direction) {
                case UP:
                    newHead = new Point(head.getX(), head.getY() - 1);
                    break;
                case DOWN:
                    newHead = new Point(head.getX(), head.getY() + 1);
                    break;
                case LEFT:
                    newHead = new Point(head.getX() - 1, head.getY());
                    break;
                case RIGHT:
                    newHead = new Point(head.getX() + 1, head.getY());
                    break;
            }

            if (isCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addLast(newHead);
            if (newHead.equals(food)) {
                score += 1;
                this.food = null;
            } else {
                body.pollFirst();
            }
        }

        private boolean isCollision(Point newHead) {
            if (newHead.getX() < 0 || newHead.getY() < 0 || newHead.getX() >= width || newHead.getY() >= height) {
                return true;
            }
            for (Point bodyPart : body) {
                if (bodyPart.getX() == newHead.getX() && bodyPart.getY() == newHead.getY()) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || y < 0 || x >= width || y >= height || body.stream().anyMatch(bodyPart -> bodyPart.getX() == x && bodyPart.getY() == y)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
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
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }
}