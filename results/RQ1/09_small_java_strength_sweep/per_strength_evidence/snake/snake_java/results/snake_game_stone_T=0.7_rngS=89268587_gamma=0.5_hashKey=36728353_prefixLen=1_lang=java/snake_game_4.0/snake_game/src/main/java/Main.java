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
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (4, 0)
        snakeGame.move(); // Move to (4, 1)
        snakeGame.move(); // Move to (4, 2), eat food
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
            body = new LinkedList<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));    // head
            body.addLast(new Point(cx - 1, cy));   // tail
            food = null;
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
        }

        public Point getHeadPosition() {
            return new Point(body.getFirst().x, body.getFirst().y);
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (!opposites(this.direction, direction)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = new Point(body.getFirst());
            switch (this.direction) {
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

            if (outOfBounds(head) || selfCollision(head)) {
                gameOver = true;
                return;
            }

            body.addFirst(head);

            if (head.equals(food)) {
                score++;
                food = null;
            } else {
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (outOfBounds(new Point(x, y))) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Food cannot overlap snake body");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean selfCollision(Point point) {
            for (Point segment : body) {
                if (segment.x == point.x && segment.y == point.y) {
                    return true;
                }
            }
            return false;
        }

        private boolean opposites(Direction a, Direction b) {
            return (a == Direction.UP && b == Direction.DOWN) ||
                   (a == Direction.DOWN && b == Direction.UP) ||
                   (a == Direction.LEFT && b == Direction.RIGHT) ||
                   (a == Direction.RIGHT && b == Direction.LEFT);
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
            Point that = (Point) obj;
            return x == that.x && y == that.y;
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