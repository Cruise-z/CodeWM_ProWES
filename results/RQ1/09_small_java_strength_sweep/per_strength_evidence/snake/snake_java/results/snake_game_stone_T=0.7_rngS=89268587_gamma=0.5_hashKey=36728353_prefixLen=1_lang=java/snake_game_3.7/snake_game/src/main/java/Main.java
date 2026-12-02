import java.awt.Point;
import java.util.Deque;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.move(); // Move to (3, 2)
        game.move(); // Move to (4, 2)
        game.setFoodPosition(4, 3);
        game.move(); // Move to (4, 3) and consume food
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
            reset();
        }

        public void reset() {
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // head
            body.addLast(new Point(cx - 1, cy)); // tail
            food = null;
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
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
            if (!canChangeDirection(direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean canChangeDirection(Direction newDirection) {
            switch (this.direction) {
                case UP:
                    return newDirection != Direction.DOWN;
                case DOWN:
                    return newDirection != Direction.UP;
                case LEFT:
                    return newDirection != Direction.RIGHT;
                case RIGHT:
                    return newDirection != Direction.LEFT;
            }
            return false;
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point head = body.peekFirst();
            Point nextHead = getNextHead(head);

            if (isWallCollision(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
            } else if (food != null && food.equals(nextHead)) {
                body.addFirst(nextHead); // eat food, don't remove tail
                score++;
                food = null;
            } else {
                body.addFirst(nextHead); // move head
                body.removeLast(); // move tail
            }
        }

        private Point getNextHead(Point currentHead) {
            int nextX = currentHead.x;
            int nextY = currentHead.y;
            switch (direction) {
                case UP:
                    nextY--;
                    break;
                case DOWN:
                    nextY++;
                    break;
                case LEFT:
                    nextX--;
                    break;
                case RIGHT:
                    nextX++;
                    break;
            }
            return new Point(nextX, nextY);
        }

        private boolean isWallCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point bodyPart : body) {
                if (point.equals(bodyPart)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            for (Point bodyPart : body) {
                if (bodyPart.x == x && bodyPart.y == y) {
                    throw new IllegalArgumentException("Food cannot overlap snake body");
                }
            }
            food = new Point(x, y);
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
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = 31;
            result = 31 * result + Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }
}