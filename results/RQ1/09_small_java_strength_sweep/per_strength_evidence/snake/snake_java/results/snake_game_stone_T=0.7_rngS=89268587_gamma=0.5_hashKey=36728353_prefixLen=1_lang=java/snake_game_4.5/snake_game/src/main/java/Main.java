import java.awt.Point;
import java.util.Deque;
import java.util.LinkedList;

public class Main {
    
    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        
        snakeGame.changeDirection(Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0)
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

            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));      // Head
            body.addFirst(new Point(cx - 1, cy));  // Tail
        }

        public void reset() {
            body.clear();
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;

            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));      // Head
            body.addFirst(new Point(cx - 1, cy));  // Tail
            food = null;
        }

        public Main.Point getHeadPosition() {
            return new Main.Point(body.getFirst().x, body.getFirst().y);
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (!oppositeDirections(this.direction, direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = new Point(head.x, head.y);

            switch (this.direction) {
                case RIGHT:
                    newHead.x += 1;
                    break;
                case LEFT:
                    newHead.x -= 1;
                    break;
                case UP:
                    newHead.y -= 1;
                    break;
                case DOWN:
                    newHead.y += 1;
                    break;
            }

            if (collideWithWall(newHead) || collideWithSelf(newHead)) {
                gameOver = true;
            } else {
                if (food != null && newHead.equals(food)) {
                    score += 1;
                    food = null;
                } else {
                    body.pollLast(); // Remove the last element
                }
                body.offerFirst(newHead); // Add the new head
            }
        }

        public void setFoodPosition(int x, int y) {
            if (isValidPosition(x, y)) {
                for (Point segment : body) {
                    if (segment.x == x && segment.y == y) {
                        throw new IllegalArgumentException("Food cannot be set at an occupied position.");
                    }
                }
                this.food = new Point(x, y);
            } else {
                throw new IllegalArgumentException("Food must be set within grid bounds.");
            }
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && y >= 0 && x < width && y < height;
        }

        private boolean collideWithWall(Point point) {
            return !isValidPosition(point.x, point.y);
        }

        private boolean collideWithSelf(Point point) {
            for (Point segment : body) {
                if (segment.x == point.x && segment.y == point.y) {
                    return true;
                }
            }
            return false;
        }

        private boolean oppositeDirections(Direction dir1, Direction dir2) {
            return (dir1 == Direction.RIGHT && dir2 == Direction.LEFT) ||
                   (dir1 == Direction.LEFT && dir2 == Direction.RIGHT) ||
                   (dir1 == Direction.UP && dir2 == Direction.DOWN) ||
                   (dir1 == Direction.DOWN && dir2 == Direction.UP);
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
            Point that = (Point) obj;
            return x == that.x && y == that.y;
        }

        @Override
        public int hashCode() {
            int result = 31 * x + (int) y;
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}