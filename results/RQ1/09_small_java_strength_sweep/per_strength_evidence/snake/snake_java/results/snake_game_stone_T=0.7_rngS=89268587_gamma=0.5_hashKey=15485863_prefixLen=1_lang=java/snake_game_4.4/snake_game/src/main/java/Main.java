// src/main/java/Main.java

import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        game.move(); // Move RIGHT from initial (2,2) to (3,2)
        game.setFoodPosition(4, 2);
        game.move(); // Move RIGHT from (3,2) to (4,2), eat food
        game.move(); // Move RIGHT from (4,2) to (5,2), hit wall, game over
        game.reset();
        game.move(); // Move RIGHT from initial (2,2) to (3,2)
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
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
            body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));       // Head
            body.addLast(new Point(cx - 1, cy));      // Tail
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
                return;
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point nextHead = getNextHeadPosition();

            // Check wall collision
            if (nextHead.x < 0 || nextHead.x >= width || nextHead.y < 0 || nextHead.y >= height) {
                gameOver = true;
                return;
            }

            // Check self collision
            if (body.contains(nextHead)) {
                gameOver = true;
                return;
            }

            // Move snake
            body.addFirst(nextHead);

            // Check food consumption
            if (nextHead.equals(food)) {
                score++;
                // Do not remove the last segment, growing by 1
                food = null;
            } else {
                // Remove tail segment
                body.pollLast();
            }
        }

        private Point getNextHeadPosition() {
            Point head = body.peekFirst();
            switch (direction) {
                case RIGHT:
                    return new Point(head.x + 1, head.y);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                default:
                    throw new IllegalStateException("Unknown direction");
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
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }
}