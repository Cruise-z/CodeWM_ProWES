import java.awt.Point;
import java.util.Deque;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.move(); // Move right from default (2,2) to (3,2)
        snakeGame.changeDirection(Direction.LEFT); // Ignored
        snakeGame.move(); // Move to (4,2)
        snakeGame.setFoodPosition(4, 3);
        snakeGame.move(); // Move to (4,3) and consume food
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
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // Head
            body.addFirst(new Point(cx - 1, cy)); // Tail
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // Head
            body.addFirst(new Point(cx - 1, cy)); // Tail
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Point getHeadPosition() {
            return new Point(body.getFirst());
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

            Point head = new Point(getHeadPosition());
            switch (direction) {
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

            if (food != null && head.equals(food)) {
                score++;
                body.addFirst(head);
                food = null;
            } else {
                body.addFirst(head);
                body.removeLast();
            }
        }

        public void setFoodPosition(int x, int y) {
            if (outOfBounds(new Point(x, y))) {
                throw new IllegalArgumentException("Food position is out of bounds");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("Food position is occupied by the snake");
                }
            }
            this.food = new Point(x, y);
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

        private boolean oppositeDirections(Direction dir1, Direction dir2) {
            return (dir1 == Direction.UP && dir2 == Direction.DOWN) ||
                   (dir1 == Direction.DOWN && dir2 == Direction.UP) ||
                   (dir1 == Direction.LEFT && dir2 == Direction.RIGHT) ||
                   (dir1 == Direction.RIGHT && dir2 == Direction.LEFT);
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