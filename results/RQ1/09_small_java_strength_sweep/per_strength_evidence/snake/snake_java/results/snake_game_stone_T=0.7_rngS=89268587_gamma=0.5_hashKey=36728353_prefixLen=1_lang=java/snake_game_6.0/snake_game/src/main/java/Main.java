import java.awt.Point;
import java.util.Deque;
import java.util.LinkedList;

public class Main {
    
    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        
        snakeGame.changeDirection(Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
    }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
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
            this.body = new LinkedList<>();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;

            int cx = width / 2;
            int cy = height / 2;
            this.body.addFirst(new Point(cx, cy));    // head
            this.body.addFirst(new Point(cx - 1, cy)); // tail
        }

        public void reset() {
            this.body.clear();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;

            int cx = width / 2;
            int cy = height / 2;
            this.body.addFirst(new Point(cx, cy));    // head
            this.body.addFirst(new Point(cx - 1, cy)); // tail
            this.food = null;
        }

        public Main.Point getHeadPosition() {
            return body.peekFirst();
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

        private boolean opposites(Direction a, Direction b) {
            if (a == Direction.UP && b == Direction.DOWN) return true;
            if (a == Direction.DOWN && b == Direction.UP) return true;
            if (a == Direction.LEFT && b == Direction.RIGHT) return true;
            if (a == Direction.RIGHT && b == Direction.LEFT) return true;
            return false;
        }

        public void move() {
            if (gameOver) return;

            Point head = body.peekFirst();
            Point nextHead = getNextHead(head);

            if (outOfBounds(nextHead) || collisionSelf(nextHead)) {
                gameOver = true;
            } else {
                body.addFirst(nextHead);

                if (nextHead.equals(food)) {
                    score += 1;
                    food = null;
                } else {
                    body.removeLast(); // Remove the last segment if food was not eaten
                }
            }
        }

        private Point getNextHead(Point currentHead) {
            switch (this.direction) {
                case RIGHT:
                    return new Point(currentHead.x + 1, currentHead.y);
                case LEFT:
                    return new Point(currentHead.x - 1, currentHead.y);
                case UP:
                    return new Point(currentHead.x, currentHead.y - 1);
                case DOWN:
                    return new Point(currentHead.x, currentHead.y + 1);
                default:
                    throw new IllegalStateException("Unexpected direction: " + this.direction);
            }
        }

        private boolean collisionSelf(Point point) {
            for (int i = 0; i < this.body.size() - 1; i++) {
                if (this.body.contains(point))
                    return true;
            }
            return false;
        }

        private boolean collisionSelfLegacy(Point point) {
            for (int i = 0; i < this.body.size() - 1; i++) {
                Point p = this.body.pollLast(); // Remove the last element temporarily
                if (point.equals(p)) {
                     this.body.addFirst(point);
                     this.body.addFirst(body.getFirst());
                    return true;
                 }
                 this.body.addFirst(point);
            }
            return false;
        }

        private boolean outOfBounds(Point point) {
            return (point.x < 0 || point.x >= width || point.y < 0 || point.y >= height);
        }

        public void setFoodPosition(int x, int y) {
            if (outOfBounds(new Point(x, y))) {
                throw new IllegalArgumentException("(x, y) is not in bounds");
            }
            for (Point segment : body) {
                if (segment.x == x && segment.y == y) {
                    throw new IllegalArgumentException("(x, y) is already occupied by the body");
                }
            }
            this.food = new Point(x, y);
        }

       public int getSnakeLength() {
           return body.size();
       }
    }
}