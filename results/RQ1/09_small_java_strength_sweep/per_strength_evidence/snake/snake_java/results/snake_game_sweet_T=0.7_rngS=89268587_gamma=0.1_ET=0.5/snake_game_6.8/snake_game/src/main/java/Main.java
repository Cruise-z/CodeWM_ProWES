
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        // Create a sample SnakeGame instance with a 5x5 grid
        SnakeGame game = new SnakeGame(5, 5);
        
        // Example demo: turn right (default direction), move (2,0)->(3,0)->(4,0)
        game.move(); // 2,0 -> 3,0
        game.move(); // 3,0 -> 4,0
        
        // Print final head position: (4,0), score: 0, length: 2
        System.out.println("Head is at: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Length: " + game.getSnakeLength());
            
        // Place food at (3,0) and move the snake so it lands on the food
        game.setFoodPosition(3, 0);
        game.changeDirection(Direction.LEFT);
        game.move(); // 4,0 -> 3,0 - consumes food at (3,0)

        // Print final head position: (3,0), score: 1, length: 3
        System.out.println("Head is at: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Length: " + game.getSnakeLength());
            
        // Example demo reset back to start: turn right (default direction), move (2,0)->(3,0)->(4,0)
        game.reset();
        game.move();
        game.move();

        // Print final head position: (4,0), score: 0, length: 2
        System.out.println("After reset");
        System.out.println("Head is at: " + game.getHeadPosition());
        System.out.println("Score: " + game.getScore());
        System.out.println("Length: " + game.getSnakeLength());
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
            this.body = new ArrayDeque<>();
            int centerX = width / 2;
            int centerY = height / 2;
            this.body.add(new Point(centerX, centerY));
            this.body.add(new Point(centerX - 1, centerY));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public void reset() {
            this.body.clear();
            int centerX = width / 2;
            int centerY = height / 2;
            this.body.add(new Point(centerX, centerY));
            this.body.add(new Point(centerX - 1, centerY));
            this.direction = Direction.RIGHT;
            this.score = 0;
            this.gameOver = false;
            this.food = null;
        }

        public Point getHeadPosition() {
            return this.body.peekFirst();
        }

        public int getScore() {
            return this.score;
        }

        public boolean isGameOver() {
            return this.gameOver;
        }

        public void changeDirection(Direction direction) {
            if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
                (this.direction == Direction.DOWN && direction == Direction.UP) ||
                (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
                (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
                return; // Ignore invalid moves
            }
            this.direction = direction;
        }

        public void move() {
            if (this.gameOver) {
                return;
            }
            Point head = this.body.peekFirst();
            Point newHead = new Point(0, 0);
            switch (this.direction) {
                case UP:
                    newHead = new Point(head.x, head.y - 1);
                    break;
                case DOWN:
                    newHead = new Point(head.x, head.y + 1);
                    break;
                case LEFT:
                    newHead = new Point(head.x - 1, head.y);
                    break;
                case RIGHT:
                    newHead = new Point(head.x + 1, head.y);
                    break;
            }
            if (isCollision(newHead)) {
                this.gameOver = true;
                return;
            }
            this.body.addFirst(newHead);
            if (newHead.equals(this.food)) {
                this.score++;
                this.food = null;
            } else {
                this.body.removeLast();
            }
        }

        private boolean isCollision(Point newHead) {
            for (Point point : this.body) {
                if (point.equals(newHead)) {
                    return true;
                }
            }
            return newHead.x < 0 || newHead.x >= this.width || newHead.y < 0 || newHead.y >= this.height;
        }

        public void setFoodPosition(int x, int y) {
            if (x < 0 || x >= this.width || y < 0 || y >= this.height || this.body.contains(new Point(x, y))) {
                throw new IllegalArgumentException("Invalid food position");
            }
            this.food = new Point(x, y);
        }

        public int getSnakeLength() {
            return this.body.size();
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
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}