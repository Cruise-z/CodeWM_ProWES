import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), consume food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and end game

        assert !snakeGame.isGameOver(); // First move should not end game
        assert snakeGame.getScore() == 1; // Score should be 1 after consuming food
        assert snakeGame.getSnakeLength() == 3; // Length should be 3 after consuming food
        assert snakeGame.getHeadPosition().equals(new Point(4, 2)); // Head should be at (4,2)

        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and end game

        assert snakeGame.isGameOver(); // Game should be over after hitting the wall
        assert snakeGame.getScore() == 1; // Score should remain 1
        assert snakeGame.getSnakeLength() == 3; // Length should remain 3
        assert snakeGame.getHeadPosition().equals(new Point(4, 2)); // Head position should remain (4,2)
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
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.body = new ArrayDeque<>();
            int cx = width / 2;
            int cy = height / 2;
            this.body.addFirst(new Point(cx, cy)); // Head
            this.body.addLast(new Point(cx - 1, cy)); // Tail
            this.food = null;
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

            Point newHead = new Point(newX, newY);

            // Check wall collision
            if (newX < 0 || newX >= width || newY < 0 || newY >= height) {
                gameOver = true;
                return;
            }

            // Check self collision
            for (Point bodyPart : body) {
                if (bodyPart.equals(newHead)) {
                    gameOver = true;
                    return;
                }
            }

            // Move snake and check food consumption
            body.addFirst(newHead);
            if (newHead.equals(food)) {
                score++;
            } else {
                body.pollLast(); // Remove tail
            }
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position out of bounds");
            }
            for (Point bodyPart : body) {
                if (bodyPart.x == x && bodyPart.y == y) {
                    throw new IllegalArgumentException("Food position occupied by snake");
                }
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return body.size();
        }

    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;

            // Overriding equals and hashCode to compare Points correctly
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
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }
}