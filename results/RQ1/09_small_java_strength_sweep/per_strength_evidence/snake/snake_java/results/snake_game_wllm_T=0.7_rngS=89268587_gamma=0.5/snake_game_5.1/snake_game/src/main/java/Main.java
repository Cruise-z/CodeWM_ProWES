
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
            body = new LinkedList<>();
            initGame();
        }

        private void initGame() {
            score = 0;
            gameOver = false;
            food = null;
            direction = Direction.RIGHT;
            body.clear();
            int cx = width / 2;
            int cy = height / 2;
            body.addFirst(new Point(cx, cy));
            body.addFirst(new Point(cx - 1, cy));
        }

        public void reset() {
            initGame();
        }

        public Point getHeadPosition() {
            return new Point(body.peekFirst());
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void changeDirection(Direction direction) {
            if (isOppositeDirection(this.direction, direction)) {
                return;
            }
            this.direction = direction;
        }

        private boolean isOppositeDirection(Direction d1, Direction d2) {
            return (d1 == Direction.UP && d2 == Direction.DOWN) ||
                   (d1 == Direction.DOWN && d2 == Direction.UP) ||
                   (d1 == Direction.LEFT && d2 == Direction.RIGHT) ||
                   (d1 == Direction.RIGHT && d2 == Direction.LEFT);
        }

        public void move() {
            if (gameOver) {
                return;
            }
            Point nextHead = getNextPosition();
            if (isCollision(nextHead)) {
                gameOver = true;
                return;
            }
            body.addFirst(nextHead);
            if (isEating()) {
                score += 1;
            } else {
                body.pollLast();
            }
        }

        private boolean isEating() {
            return getHeadPosition().equals(food);
        }

        private boolean isCollision(Point headPosition) {
            return outOfBounds(headPosition) || body.contains(headPosition);
        }

        private boolean outOfBounds(Point headPosition) {
            return headPosition.x < 0 || headPosition.x >= width ||
                   headPosition.y < 0 || headPosition.y >= height;
        }

        private Point getNextPosition() {
            Point headPosition = getHeadPosition();
            switch (direction) {
                case RIGHT:
                    return new Point(headPosition.x + 1, headPosition.y);
                case LEFT:
                    return new Point(headPosition.x - 1, headPosition.y);
                case UP:
                    return new Point(headPosition.x, headPosition.y - 1);
                case DOWN:
                    return new Point(headPosition.x, headPosition.y + 1);
                default:
                    return headPosition;
            }
        }

        public int getSnakeLength() {
            return body.size();
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                throw new IllegalArgumentException("Food position outside of grid");
            }
            Point potentialFoodPosition = new Point(x, y);
            if (body.contains(potentialFoodPosition)) {
                throw new IllegalArgumentException("Food cannot occupy snake's body");
            }
            food = potentialFoodPosition;
        }
    }

    public static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame(5, 5);
        System.out.println("Initial Head Position: " + game.getHeadPosition());
        System.out.println("Initial Score: " + game.getScore());
        System.out.println("Initial Length: " + game.getSnakeLength());
        System.out.println("Initial Game Over State: " + game.isGameOver());

        // Move right into wall
        for (int i = 0; i < 6; i++) {
            if (!game.isGameOver()) {
                game.changeDirection(Direction.RIGHT);
                game.move();
                System.out.println("Move " + (i + 1) + ":");
                System.out.println(" Head Position: " + game.getHeadPosition());
                System.out.println(" Score: " + game.getScore());
                System.out.println(" Snake Length: " + game.getSnakeLength());
                System.out.println(" Game Over State: " + game.isGameOver());
            }
        }
    }
}