import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

class Main {
    public static void main(String[] args) {
        // Create a demo SnakeGame instance
        SnakeGame game = new SnakeGame(5, 5);
        
        // Perform a few deterministic moves
        game.changeDirection(Direction.RIGHT); // No-op since default is RIGHT
        game.move(); // Move head to (3,2)
        game.setFoodPosition(4, 2); // Place food at (4,2)
        game.move(); // Move head to (4,2), consume food, increase score, grow snake
        
        // Return normally without external IO, GUI, or System.exit
    }

    static class SnakeGame {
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
            this.body = new ArrayDeque<>();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            int centerX = width / 2;
            int centerY = height / 2;
            body.add(new Point(centerX, centerY));
            body.add(new Point(centerX - 1, centerY));
        }

        public void reset() {
            body.clear();
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            int centerX = width / 2;
            int centerY = height / 2;
            body.add(new Point(centerX, centerY));
            body.add(new Point(centerX - 1, centerY));
            this.food = null;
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
            if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction != Direction.UP) ||
                (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
                this.direction = direction;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point nextHead = new Point(head.x, head.y);

            switch (direction) {
                case UP:
                    nextHead.y--;
                    break;
                case DOWN:
                    nextHead.y++;
                    break;
                case LEFT:
                    nextHead.x--;
                    break;
                case RIGHT:
                    nextHead.x++;
                    break;
            }

            if (isOutOfBounds(nextHead) || isSelfCollision(nextHead)) {
                gameOver = true;
                return;
            }

            body.push(nextHead);

            if (food != null && nextHead.equals(food)) {
                score++;
                food = null;
            } else {
                body.pollLast();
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

        private boolean isOutOfBounds(Point point) {
            return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
        }

        private boolean isSelfCollision(Point point) {
            return body.size() > 2 && body.contains(point);
        }
    }

    static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }

    static class Point {
        public final int x;
        public final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof Point) {
                Point other = (Point) obj;
                return x == other.x && y == other.y;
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