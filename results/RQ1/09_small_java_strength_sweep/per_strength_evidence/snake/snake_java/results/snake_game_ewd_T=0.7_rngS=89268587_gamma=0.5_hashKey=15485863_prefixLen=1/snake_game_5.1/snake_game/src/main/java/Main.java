// src/main/java/Main.java

import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);

        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        snakeGame.setFoodPosition(2, 4);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,4), Food consumed, score increased, length increased, Head position becomes (2,5)
    }

    public static final class SnakeGame {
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

            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
            food = null;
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
            if (oppositeDirection(this.direction, direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean oppositeDirection(Direction d1, Direction d2) {
            switch (d1) {
                case UP:
                    return d2 == Direction.DOWN;
                case DOWN:
                    return d2 == Direction.UP;
                case LEFT:
                    return d2 == Direction.RIGHT;
                case RIGHT:
                default:
                    return d2 == Direction.LEFT;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead = getNextHeadPosition();

            if (collidedWithSelf(newHead) || isOutOfBound(newHead)) {
                gameOver = true;
                return;
            } 

            if (newHead.equals(food)) {
                consumeFood(newHead);
            } else {
                body.pollLast(); // Remove tail
                body.addFirst(newHead);
            }
        }

        private Point getNextHeadPosition() {
            Point head = body.peekFirst();
            switch (direction) {
                case RIGHT:
                    return new Point(head.x + 1, head.y);
                case DOWN:
                    return new Point(head.x, head.y + 1);
                case LEFT:
                    return new Point(head.x - 1, head.y);
                case UP:
                default:
                    return new Point(head.x, head.y - 1);
            }
        }

        private boolean collidedWithSelf(Point point) {
            for (Point bodyPart : body) {
                if (bodyPart.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isOutOfBound(Point point) {
            int px = point.x;
            int py = point.y;

            return px < 0 || px >= width || py < 0 || py >= height;
        }

        private void consumeFood(Point point) {
            score++;
            body.addFirst(newHead);
            food = null;
        }

        public void setFoodPosition(int x, int y) {
            Point newFood = new Point(x, y);

            for (Point bodyPart : body) {
                if (bodyPart.equals(newFood) || isOutOfBound(newFood)) {
                    throw new IllegalArgumentException("Invalid position for food");
                }
            }

            food = new Point(x, y);    
        }

        public int getSnakeLength() {
            return body.size();
        }

    }

    public static final class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;

            if (x < 0 || y < 0) {
                throw new IllegalArgumentException("Coordinates cannot be negative: (" + x + ", " + y + ")");
            }
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            
            if (!(obj instanceof Point point)) {
                return false;
            } 

            return x == point.x && y == point.y; 
        }

        @Override 
        public int hashCode() {
            int result = Integer.hashCode(this.x);
            result = result * 31 + Integer.hashCode(this.y);
            return result; 
        }

    }

    public static final enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

}