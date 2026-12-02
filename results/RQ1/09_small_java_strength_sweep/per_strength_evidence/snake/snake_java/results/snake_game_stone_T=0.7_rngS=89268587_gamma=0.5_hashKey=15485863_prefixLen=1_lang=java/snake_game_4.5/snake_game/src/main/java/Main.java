// src/main/java/Main.java

import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);

        snakeGame.move(); // Move RIGHT
        snakeGame.move(); // Move RIGHT
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, consume food
        snakeGame.move(); // Move RIGHT
        snakeGame.changeDirection(Direction.UP);
        snakeGame.move(); // Move UP
        snakeGame.move(); // Move UP
        snakeGame.move(); // Move UP, hit wall, game over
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
            int centerX = width / 2;
            int centerY = height / 2;
            body = new ArrayDeque<>();
            body.add(new Point(centerX, centerY));
            body.add(new Point(centerX - 1, centerY));
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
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
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return; // Ignore reverse direction
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.getFirst();
            Point nextHead = getNextHeadPosition();

            if (collidedWithSelf(nextHead) || isOutOfBound(nextHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(nextHead);
            if (nextHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.pollLast(); // Remove tail
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height || body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

        private Point getNextHeadPosition() {
            Point head = body.getFirst();
            int nx = head.x;
            int ny = head.y;

            switch (direction) {
                case RIGHT:
                    nx++;
                    break;
                case LEFT:
                    nx--;
                    break;
                case UP:
                    ny--;
                    break;
                case DOWN:
                    ny++;
                    break;
            }

            return new Point(nx, ny);
        }

        private boolean collidedWithSelf(Point point) {
            return body.contains(point);
        }

        private boolean isOutOfBound(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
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