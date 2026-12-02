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
                return; // Ignore opposite directions
            }
            this.direction = direction;
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextHeadPosition();

            if (isWallCollision(newHead) || isSelfCollision(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);
            if (newHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.pollLast(); // Remove tail
            }
        }

        private Point getNextHeadPosition() {
            Point head = body.peekFirst();
            int newX = head.x;
            int newY = head.y;

            switch (direction) {
                case UP:
                    newY--;
                    break;
                case DOWN:
                    newY++;
                    break;
                case LEFT:
                    newX--;
                    break;
                case RIGHT:
                    newX++;
                    break;
            }

            return new Point(newX, newY);
        }

        private boolean isWallCollision(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        public void setFoodPosition(int x, int y) {
            Point newFood = new Point(x, y);

            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }

            for (Point bodyPart : body) {
                if (bodyPart.equals(newFood)) {
                    throw new IllegalArgumentException("Food position cannot overlap with snake");
                }
            }

            food = newFood;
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
            if (obj instanceof Point other) {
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
    }
}