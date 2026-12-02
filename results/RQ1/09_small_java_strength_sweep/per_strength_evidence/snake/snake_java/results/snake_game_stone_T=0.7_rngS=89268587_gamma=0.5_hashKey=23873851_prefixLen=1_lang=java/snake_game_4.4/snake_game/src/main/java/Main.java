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

        public void reset() {
            body.clear();
            initSnake();
            food = null;
            score = 0;
            gameOver = false;
        }

        private void initSnake() {
            int centerX = width / 2;
            int centerY = height / 2;
            body.add(new Point(centerX, centerY));
            body.add(new Point(centerX - 1, centerY));
        }

        public Main.Point getHeadPosition() {
            return body.peek();
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (canChangeDirection(direction)) {
                this.direction = direction;
            }
        }

        private boolean canChangeDirection(Direction newDirection) {
            if (body.size() < 2) {
                return true;
            }
            Point head = body.peek();
            Point second = body.peekFirst();

            if (head.x == second.x && Math.abs(head.y - second.y) == 1) {
                return newDirection != Direction.UP && newDirection != Direction.DOWN;
            } else if (head.y == second.y && Math.abs(head.x - second.x) == 1) {
                return newDirection != Direction.LEFT && newDirection != Direction.RIGHT;
            }
            return true;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peek();
            Point newHead = new Point(head.x, head.y);

            switch (direction) {
                case UP:
                    newHead.y--;
                    break;
                case DOWN:
                    newHead.y++;
                    break;
                case LEFT:
                    newHead.x--;
                    break;
                case RIGHT:
                    newHead.x++;
                    break;
            }

            if (isOutOfBounds(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.push(newHead);

            if (newHead.equals(food)) {
                food = null;
                score++;
            } else {
                body.pollLast();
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
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(foodPosition)) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = foodPosition;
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