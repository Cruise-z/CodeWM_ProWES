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
                throw new IllegalArgumentException("Food cannot be set out of bounds");
            }
            if (snakeOccupiesCell(new Point(x, y))) {
                throw new IllegalArgumentException("Food cannot overlap snake body");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean outOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean snakeOccupiesCell(Point point) {
            return body.stream().anyMatch(p -> p.equals(point));
        }

        private boolean selfCollision(Point point) {
            return snakeOccupiesCell(point);
        }

        private boolean opposites(Direction dir1, Direction dir2) {
            return (dir1 == Direction.UP && dir2 == Direction.DOWN) ||
                   (dir1 == Direction.DOWN && dir2 == Direction.UP) ||
                   (dir1 == Direction.LEFT && dir2 == Direction.RIGHT) ||
                   (dir1 == Direction.RIGHT && dir2 == Direction.LEFT);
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
            int result = 31 * x + y;
            return result;
        }
    }
}