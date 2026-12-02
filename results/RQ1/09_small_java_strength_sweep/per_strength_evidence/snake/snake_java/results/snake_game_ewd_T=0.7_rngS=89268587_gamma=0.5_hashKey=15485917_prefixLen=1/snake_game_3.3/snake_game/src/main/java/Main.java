import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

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
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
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
            reset();
        }

        public void reset() {
            body = new ArrayDeque<>();
            body.addLast(new Point(width / 2, height / 2));
            body.addLast(new Point((width / 2) - 1, height / 2));
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
        }

        public Point getHeadPosition() {
            if (!body.isEmpty()) {
                return body.peekFirst();
            }
            throw new IllegalStateException("Snake body should not be empty");
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (!oppositeDirection(this.direction, direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point currentHead = getHeadPosition();
            Point newHead = getNextHead(currentHead);

            // Wall collision detection
            if (!isWithinBounds(newHead)) {
                gameOver = true;
                return;
            }

            // Self collision detection
            if (body.contains(newHead)) {
                gameOver = true;
                return;
            }

            // Move the snake
            body.addFirst(newHead);

            // Check for food
            if (newHead.equals(food)) {
                score++;
                food = null; // Consume food
            } else {
                body.removeLast(); // Move tail forward
            }
        }

        public void setFoodPosition(int x, int y) {
            Point potentialFood = new Point(x, y);
            if (!isWithinBounds(potentialFood)) {
                throw new IllegalArgumentException("Food position is out of bounds: (" + x + "," + y + ")");
            }
            if (body.contains(potentialFood)) {
                throw new IllegalArgumentException("Food position is occupied by snake: (" + x + "," + y + ")");
            }
            food = potentialFood;
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point getNextHead(Point currentHead) {
            switch (direction) {
                case UP:
                    return new Point(currentHead.x, currentHead.y - 1);
                case DOWN:
                    return new Point(currentHead.x, currentHead.y + 1);
                case LEFT:
                    return new Point(currentHead.x - 1, currentHead.y);
                case RIGHT:
                    return new Point(currentHead.x + 1, currentHead.y);
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isWithinBounds(Point point) {
            return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
        }

        private boolean oppositeDirection(Direction dir1, Direction dir2) {
            if (dir1 == null || dir2 == null) {
                return false;
            }
            switch (dir1) {
                case UP:
                    return dir2 == Direction.DOWN;
                case DOWN:
                    return dir2 == Direction.UP;
                case LEFT:
                    return dir2 == Direction.RIGHT;
                case RIGHT:
                    return dir2 == Direction.LEFT;
                default:
                    return false;
            }
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        game.move();
        game.move();
        System.out.println("Game Over: " + game.isGameOver());
        System.out.println("Score: " + game.getScore());
        System.out.println("Snake Length: " + game.getSnakeLength());
        System.out.println("Head Position: (" + game.getHeadPosition().x + "," + game.getHeadPosition().y + ")");
    }
}