
import java.util.Deque;
import java.util.LinkedList;

public class Main {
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
            this.food = null;
            this.score = 0;
            this.gameOver = false;
            initSnake();
        }

        private void initSnake() {
            body.clear();
            body.addFirst(getInitialTail());
            body.addFirst(getInitialHead());
        }

        private Point getInitialTail() {
            int cx = width / 2;
            int cy = height / 2;
            return new Point(cx - 1, cy);
        }

        private Point getInitialHead() {
            int cx = width / 2;
            int cy = height / 2;
            return new Point(cx, cy);
        }

        public void reset() {
            initSnake();
            food = null;
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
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
            if (isOppositeDirection(direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOppositeDirection(Direction newDirection) {
            switch (direction) {
                case UP:
                    return newDirection == Direction.DOWN;
                case DOWN:
                    return newDirection == Direction.UP;
                case LEFT:
                    return newDirection == Direction.RIGHT;
                case RIGHT:
                    return newDirection == Direction.LEFT;
                default:
                    return false;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point nextHead = getNextHeadPosition();
            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }
            if (isFoodPosition(nextHead)) {
                score++;
            } else {
                body.pollLast();
            }
            body.addFirst(nextHead);
        }

        private boolean isCollision(Point headPosition) {
            return isOutOfBound(headPosition) || isBodyCollision(headPosition);
        }

        private boolean isOutOfBound(Point headPosition) {
            return headPosition.x < 0 || headPosition.x >= width ||
                   headPosition.y < 0 || headPosition.y >= height;
        }

        private boolean isBodyCollision(Point headPosition) {
            return body.contains(headPosition);
        }

        private boolean isFoodPosition(Point headPosition) {
            return headPosition.equals(food);
        }

        private Point getNextHeadPosition() {
            Point headPosition = getHeadPosition();
            switch (direction) {
                case UP:
                    return new Point(headPosition.x, headPosition.y - 1);
                case DOWN:
                    return new Point(headPosition.x, headPosition.y + 1);
                case LEFT:
                    return new Point(headPosition.x - 1, headPosition.y);
                case RIGHT:
                    return new Point(headPosition.x + 1, headPosition.y);
                default:
                    return headPosition;
            }
        }

        public void setFoodPosition(int x, int y) {
            Point potentialFoodPosition = new Point(x, y);
            if (isOutOfBound(potentialFoodPosition) || body.contains(potentialFoodPosition)) {
                throw new IllegalArgumentException("Invalid food position: out of bound or on snake's body");
            }
            food = potentialFoodPosition;
        }

        public int getSnakeLength() {
            return body.size();
        }
    }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Point)) {
                return false;
            }
            Point p = (Point) o;
            return this.x == p.x && this.y == p.y;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        System.out.println("Initial Head Position: " + game.getHeadPosition());
        System.out.println("Initial Score: " + game.getScore());
        System.out.println("Initial Body Length: " + game.getSnakeLength());
        System.out.println("Initial Game Over State: " + game.isGameOver());

        // Perform some test moves
        System.out.println("Move Right...");
        game.changeDirection(Direction.RIGHT);
        game.move();
        System.out.println("After move Right: ");
        System.out.println("Head Position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Body Length: " + game.getSnakeLength());
        System.out.println("Game Over State: " + game.isGameOver());

        System.out.println("Move Right...");
        game.changeDirection(Direction.RIGHT);
        game.move();
        System.out.println("After move Right: ");
        System.out.println("Head Position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Body Length: " + game.getSnakeLength());
        System.out.println("Game Over State: " + game.isGameOver());

        // Place food at (4, 2)
        System.out.println("Set Food at (4, 2)");
        game.setFoodPosition(4, 2);

        // Move Right to eat the food
        System.out.println("Move Right...");
        game.changeDirection(Direction.RIGHT);
        game.move();
        System.out.println("After move Right (eat the food):");
        System.out.println("Head Position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Body Length: " + game.getSnakeLength());
        System.out.println("Food Consumed: true");

        // Move Right into wall
        System.out.println("Move Right...");
        game.changeDirection(Direction.RIGHT);
        game.move();
        System.out.println("After move Right (hit wall):");
        System.out.println("Head Position: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Body Length: " + game.getSnakeLength());
        System.out.println("Game Over State: " + game.isGameOver());
    }
}