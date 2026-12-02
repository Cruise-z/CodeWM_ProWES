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
            return body.peek();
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

            body.addFirst(newHead);

            if (newHead.equals(food)) {
                score += 1;
                food = null;
            } else {
                body.pollLast();
            }
        }

        private boolean isCollision(Point newHead) {
            return outOfBounds(newHead) || selfColliding(newHead);
        }

        private boolean outOfBounds(Point point) {
            return point.getX() < 0 || point.getX() >= width || point.getY() < 0 || point.getY() >= height;
        }

        private boolean selfColliding(Point newHead) {
            for (Point bodyPart : body) {
                if (bodyPart.getX() == newHead.getX() && bodyPart.getY() == newHead.getY()) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (outOfBounds(new Point(x, y)) || body.stream().anyMatch(bodyPart -> bodyPart.getX() == x && bodyPart.getY() == y)) {
                throw new IllegalArgumentException("Invalid food position");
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

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}