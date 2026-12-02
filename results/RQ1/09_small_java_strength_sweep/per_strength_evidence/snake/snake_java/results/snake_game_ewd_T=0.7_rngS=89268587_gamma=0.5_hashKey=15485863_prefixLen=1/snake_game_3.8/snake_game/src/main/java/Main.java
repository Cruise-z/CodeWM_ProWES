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
        assert game.getHeadPosition().equals(new Point(2, 2));
        assert game.getSnakeLength() == 2;

        game.setFoodPosition(3, 2);
        game.move(); // Move RIGHT from (2,2) to (3,2), eat food
        assert game.isGameOver();
        assert game.getScore() == 0;
        assert game.getHeadPosition().equals(new Point(2, 2));
        assert game.getSnakeLength() == 2;

        game.reset();
        game.setFoodPosition(3, 2);
        game.move(); // Move RIGHT from (2,2) to (3,2), eat food
        assert game.getScore() == 1;
        assert game.getSnakeLength() == 3;
        assert game.isGameOver();
        assert game.getHeadPosition().equals(new Point(3, 2));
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
            int cx = width / 2;
            int cy = height / 2;
            body = new ArrayDeque<>();
            body.addFirst(new Point(cx, cy));    // Head
            body.addLast(new Point(cx - 1, cy));   // Tail
            direction = Direction.RIGHT;
            score = 0;
            gameOver = false;
            food = null;
        }

        public Point getHeadPosition() {
            return body.peekFirst();
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (oppositeDirection(this.direction, direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean oppositeDirection(Direction a, Direction b) {
            switch (a) {
                case UP:
                    return b == Direction.DOWN;
                case DOWN:
                    return b == Direction.UP;
                case LEFT:
                    return b == Direction.RIGHT;
                case RIGHT:
                    return b == Direction.LEFT;
                default:
                    return false;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextHeadPosition(head);

            if (collidesWithSelf(newHead) || collidesWithWall(newHead)) {
                gameOver = true;
                return;
            }

            body.addFirst(newHead);
            score++;

            if (newHead.equals(food)) {
                food = null;
            } else {
                body.pollLast(); // Remove tail
                score--;
            }
        }

        private Point getNextHeadPosition(Point head) {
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

        private boolean collidesWithSelf(Point point) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        private boolean collidesWithWall(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        public void setFoodPosition(int x, int y) {
            Point newFood = new Point(x, y);
            for (Point bodyPart : body) {
                if (bodyPart.equals(newFood)) {
                    throw new IllegalArgumentException("Food position cannot overlap with snake");
                }
            }
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position is out of bounds");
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

            if (!isValidPoint(x) || !isValidPoint(y)) {
                throw new IllegalArgumentException("Coordinates must be non-negative integers");
            }
        }

        private boolean isValidPoint(int coordinate) {
            return coordinate >= 0;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }
}