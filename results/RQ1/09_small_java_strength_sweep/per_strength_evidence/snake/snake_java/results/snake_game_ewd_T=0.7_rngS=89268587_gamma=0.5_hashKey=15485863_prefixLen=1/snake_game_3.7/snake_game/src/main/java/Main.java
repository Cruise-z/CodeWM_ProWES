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
        game.move(); // Move RIGHT from (4,2) to (5,2), hit wall and game over
        game.reset();
        game.move(); // Move RIGHT from initial (2,2) to (3,2)

        assert !game.isGameOver();
        assert game.getScore() == 0;
        assert game.getHeadPosition().equals(new Point(3, 2));
        assert game.getSnakeLength() == 2;

        game.setFoodPosition(4, 2);
        game.move(); // Move RIGHT from (3,2) to (4,2), eat food
        assert game.isGameOver();
        assert game.getScore() == 0;
        assert game.getHeadPosition().equals(new Point(4, 2));
        assert game.getSnakeLength() == 3;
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
            body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy)); // Head
            body.addLast(new Point(cx - 1, cy)); // Tail
            direction = Direction.RIGHT;
            food = null;
        }

        public Point getHeadPosition() {
            return new Point(body.getFirst().x, body.getFirst().y); // Return a copy of the head position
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

            Point head = body.getFirst();
            Point newHead = getNextHeadPosition();

            if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
                gameOver = true; // Wall collision
                return;
            }

            for (Point segment : body) {
                if (segment.equals(newHead)) {
                    gameOver = true; // Self collision
                    return;
                }
            }

            body.addFirst(newHead);
            if (newHead.equals(food)) {
                score++;
            } else {
                body.removeLast(); // Remove tail
            }

            if (newHead.equals(food)) {
                food = null; // Consume food
            }
        }

        private Point getNextHeadPosition() {
            Point head = body.getFirst();
            switch (direction) {
                case UP:
                    return new Point(head.x, head.y - 1);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case RIGHT:
                default:
                    return new Point(head.x + 1, head.y);
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point segment : body) {
                if (segment.equals(new Point(x, y))) {
                    throw new IllegalArgumentException("Food position occupies a snake segment");
                }
            }
            food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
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
            if (obj instanceof Point) {
                Point other = (Point) obj;
                return this.x == other.x && this.y == other.y;
            }
            return false;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }
}