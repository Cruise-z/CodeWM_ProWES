import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.changeDirection(Direction.RIGHT);
        game.move();  // Head should move to (1, 2)
        game.setFoodPosition(2, 2);  // Place food at (2, 2)
        game.move();  // Head eats food, grows to length 3, moves to (2, 2)
        game.changeDirection(Direction.DOWN);  // Change direction to down
        game.move();  // Head moves to (2, 3)
        game.changeDirection(Direction.LEFT);  // Change direction to left
        game.move();  // Head moves to (1, 3)
        game.changeDirection(Direction.UP);  // Change direction to up
        game.move();  // Head collides with itself, game over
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
            initSnake();
        }

        private void initSnake() {
            int centerX = width / 2;
            int centerY = height / 2;
            body.add(new Point(centerX, centerY));
            body.add(new Point(centerX - 1, centerY));
        }

        public void reset() {
            body.clear();
            initSnake();
            food = null;
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return;  // Ignore opposite direction
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = getHeadPosition();
            Point nextHead = new Point(head.x, head.y);

            switch (direction) {
                case UP:
                    nextHead.y--;
                    break;
                case DOWN:
                    nextHead.y++;
                    break;
                case LEFT:
                    nextHead.x--;
                    break;
                case RIGHT:
                    nextHead.x++;
                    break;
            }

            if (outOfBounds(nextHead) || selfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            if (food != null && nextHead.equals(food)) {
                eatFood(nextHead);
            } else {
                normalMove(nextHead);
            }
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean selfCollision(Point point) {
            return body.contains(point);
        }

        private void eatFood(Point head) {
            body.addFirst(head);
            food = null;
            score++;
        }

        private void normalMove(Point head) {
            body.removeLast();
            body.addFirst(head);
        }

        public void setFoodPosition(int x, int y) {
            Point foodPosition = new Point(x, y);

            if (outOfBounds(foodPosition) || body.contains(foodPosition)) {
                throw new IllegalArgumentException("Invalid food position");
            }

            this.food = foodPosition;
        }

        public int getSnakeLength() {
            return body.size();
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
            return 31 * x + y;
        }
    }
}