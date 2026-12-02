import java.awt.Point;
import java.util.Deque;
import java.util.ArrayDeque;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.move(); // Move to (1, 0)
        game.move(); // Move to (2, 0)
        game.setFoodPosition(3, 0);
        game.move(); // Move to (3, 0) and eat food
        game.move(); // Move to (4, 0)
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
            reset();
        }

        public void reset() {
            body.clear();
            body.addFirst(new Point(getCenterX(), getCenterY()));
            body.addFirst(new Point(getCenterX() - 1, getCenterY()));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Main.Point getHeadPosition() {
            if (!body.isEmpty()) {
                return new Main.Point(body.getFirst().x, body.getFirst().y);
            }
            throw new IllegalStateException("Snake body should not be empty.");
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (!isValidDirection(direction)) {
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) return;
            Point head = body.peekFirst();
            Point nextHead = getNextHead(head);

            if (collideWithWall(nextHead) || collideWithSelf(nextHead)) {
                gameOver = true;
            } else {
                body.addFirst(nextHead);

                if (!nextHead.equals(food)) {
                    body.removeLast(); // Remove the last segment as the body moves
                } else {
                    score++; // Increase score for eating food
                    food = null; // Food consumed
                }
            }
        }

        public void setFoodPosition(int x, int y) {
            if (!isValidFoodPosition(x, y) || occupiesSnake(x, y)) {
                throw new IllegalArgumentException(String.format("Invalid or obstructed food position (%d, %d).", x, y));
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point getNextHead(Point currentHead) {
            Point nextHead = new Point(currentHead.x, currentHead.y);
            switch(direction) {
                case RIGHT:
                    nextHead.x += 1;
                    break;
                case LEFT:
                    nextHead.x -= 1;
                    break;
                case UP:
                    nextHead.y -= 1;
                    break;
                case DOWN:
                    nextHead.y += 1;
                    break;
            }
            return nextHead;
        }

        private boolean isValidFoodPosition(int x, int y) {
            return x >= 0 && x < width && y >= 0 && y < height;
        }

        private boolean isValidDirection(Direction direction) {
            if (this.direction == Direction.RIGHT && direction == Direction.LEFT) return false;
            if (this.direction == Direction.LEFT && direction == Direction.RIGHT) return false;
            if (this.direction == Direction.UP && direction == Direction.DOWN) return false;
            if (this.direction == Direction.DOWN && direction == Direction.UP) return false;
            return true;
        }

        private boolean collideWithWall(Point point) {
            return (point.x < 0 || point.x >= width || point.y < 0 || point.y >= height);
        }

        private boolean collideWithSelf(Point point) {
            for (Point bodyPoint : body) {
                if (point.equals(bodyPoint)) return true;
            }
            return false;
        }

        private boolean occupiesSnake(int x, int y) {
            for (Point bodyPoint : body) {
                if (bodyPoint.equals(new Point(x, y))) {
                    return true;
                }
            }
            return false;
        }

        private int getCenterX() {
            return (int) Math.floor(width / 2.0);
        }

        private int getCenterY() {
            return (int) Math.floor(height / 2.0);
        }
    }

    public static enum Direction { UP, DOWN, LEFT, RIGHT; }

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
            return 31 * x + y;
        }
    }
}