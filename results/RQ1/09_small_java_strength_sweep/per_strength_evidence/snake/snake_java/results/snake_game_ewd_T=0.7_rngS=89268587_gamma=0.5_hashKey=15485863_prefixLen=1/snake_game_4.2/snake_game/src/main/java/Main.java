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
        game.move(); // Move RIGHT from (4,2) to (5,2), hit wall and end game

        assert !game.isGameOver(); // First move is valid
        assert game.isGameOver(); // Second move results in game over
        assert game.getScore() == 1;
        assert game.getSnakeLength() == 3;
        assert game.getHeadPosition().equals(new Point(4, 2));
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
            food = null;

            int cx = width / 2;
            int cy = height / 2;

            body = new ArrayDeque<>();
            body.addFirst(new Point(cx, cy));   // Head
            body.addFirst(new Point(cx - 1, cy)); // Tail
        }

        public Point getHeadPosition() {
            return new Point(body.getFirst().x, body.getFirst().y); // Return a copy to prevent mutation
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if ((this.direction == Direction.UP && direction == Direction.DOWN)
             || (this.direction == Direction.DOWN && direction == Direction.UP)
             || (this.direction == Direction.LEFT && direction == Direction.RIGHT)
             || (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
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
                // Wall collision
                gameOver = true;
                return;
            } else if (body.stream().anyMatch(point -> point.equals(newHead))) {
                // Self collision
                gameOver = true;
                return;
            } else if (newHead.equals(food)) {
                // Eat food
                body.addFirst(newHead);
                score++;
            } else {
                // Normal move: shift the body
                body.pollLast(); // Remove tail
                body.addFirst(newHead);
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
            Point newFood = new Point(x, y);

            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            } else if (body.stream().anyMatch(point -> point.equals(newFood))) {
                throw new IllegalArgumentException("Cannot place food inside snake");
            } else {
                this.food = new Point(x, y); // Place food
            }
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

    public static final class Point {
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
            if (!(obj instanceof Point point)) {
                return false;
            } 
            return this.x == point.x && this.y == point.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(this.x);
            result = 31 * result + Integer.hashCode(this.y);
            return result;
        }

    }

}