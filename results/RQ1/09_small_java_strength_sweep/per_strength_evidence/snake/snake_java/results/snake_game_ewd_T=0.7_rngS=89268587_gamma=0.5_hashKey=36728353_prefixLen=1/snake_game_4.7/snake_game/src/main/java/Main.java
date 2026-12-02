import java.awt.Point;
import java.util.Deque;
import java.util.LinkedList;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.changeDirection(Direction.RIGHT); // No-op since default RIGHT
        snakeGame.move(); // Advance head to (1, 0)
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
            score = 0;
            gameOver = false;
            food = null;
            int centerX = width / 2;
            int centerY = height / 2;
            body.addFirst(new Point(centerX, centerY));
            body.addFirst(new Point(centerX - 1, centerY));
        }

        public Point getHeadPosition() {
            if (!body.isEmpty()) {
                return new Point(body.getFirst());
            } else {
                throw new IllegalStateException("Snake body should not be empty.");
            }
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
            Point nextHead = getNextHead(head);

            if (!isValidMove(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);

            if (nextHead.equals(food)) {
                score++;
                food = null; // Food consumed
            } else {
                body.removeLast(); // Move forward without growing
            }
        }

        private Point getNextHead(Point currentHead) {
            int nextX = currentHead.x;
            int nextY = currentHead.y;

            switch (direction) {
                case RIGHT:
                    nextX += 1;
                    break;
                case LEFT:
                    nextX -= 1;
                    break;
                case DOWN:
                    nextY += 1;
                    break;
                case UP:
                    nextY -= 1;
                    break;
            }

            return new Point(nextX, nextY);
        }

        private boolean isValidMove(Point point) {
            if (!inBounds(point) || collision(point, body)) {
                return false;
            } else {
                return true;
            }
        }

        private boolean collision(Point point, Deque<Point> body) {
            for (int i = 0; i < body.size() - 1; i++) { // Don't collide with tail
                if (point.equals(body.toArray(new Point[0])[i])) {
                    return true;
                }
            }
            return false;
        }

        private boolean inBounds(Point point) {
            return (point.x >= 0 && point.x < width && point.y >= 0 && point.y < height);
        }

        public void setFoodPosition(int x, int y) {
            Point potentialFood = new Point(x, y);
            if (!inBounds(potentialFood) || collision(potentialFood, body)) {
                throw new IllegalArgumentException("Food cannot be set at (" + x + ", " + y + ") as it's outside the bounds or collides with the body");
            } else {
                this.food = new Point(potentialFood.x, potentialFood.y);
            }
        }

        public int getSnakeLength() {
            return body.size();
        }

        private boolean oppositeDirections(Direction a, Direction b) {
            if ((a == Direction.UP && b == Direction.DOWN) ||
                (a == Direction.DOWN && b == Direction.UP) ||
                (a == Direction.LEFT && b == Direction.RIGHT) ||
                (a == Direction.RIGHT && b == Direction.LEFT)) {
                return true;
            } else {
                return false;
            }
        }
    }

    public enum Direction { UP, DOWN, LEFT, RIGHT; }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + this.x;
            result = prime * result + this.y;
            return result;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Point that = (Point)obj;

            if (this.x != that.x) return false;
            if (this.y != that.y) return false;

            return true;
        }
    }
}