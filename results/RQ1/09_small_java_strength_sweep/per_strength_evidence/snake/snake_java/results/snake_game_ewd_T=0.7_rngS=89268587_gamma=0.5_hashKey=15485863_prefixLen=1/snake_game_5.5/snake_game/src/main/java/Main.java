// This class contains the main game logic and tests.
class Main {
    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(5, 5);
        snakeGame.move(); // Move RIGHT, from initial (2,2) to (3,2)
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT, from (4,2) to (5,2), hit wall and end game

        assert !snakeGame.gameOver : "Expected game to be over";
        assert snakeGame.getScore() == 1 : "Expected score to be 1";
        assert snakeGame.getSnakeLength() == 3 : "Expected蛇length to be 3";
        assert snakeGame.getHeadPosition().equals(new Point(5, 2)) : "Expected head position to be (5,2)";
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
            body = new LinkedList<>();
            body.addFirst(new Point(cx, cy));   // Head
            body.addLast(new Point(cx - 1, cy));   // Tail
            score = 0;
            gameOver = false;
            direction = Direction.RIGHT;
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
            switch (this.direction) {
                case UP:
                case DOWN:
                    if (direction != Direction.DOWN && direction != Direction.UP)
                        this.direction = direction;
                    break;
                case RIGHT:
                case LEFT:
                if (direction != Direction.LEFT && direction != Direction.RIGHT)
                        this.direction = direction;
                    break;
            }
        }

        public void move() {
            if (gameOver) {
                return;
            }

            Point head = body.peekFirst();
            Point newHead;
            switch (direction) {
                case UP:
                    newHead = new Point(head.getX(), head.getY() - 1);
                    break;
                case DOWN:
                    newHead = new Point(head.getX(), head.getY() + 1);
                    break;
                case RIGHT:
                    newHead = new Point(head.getX() + 1, head.getY());
                    break;
                case LEFT:
                default:
                    newHead = new Point(head.getX() - 1, head.getY());
                    break;
            }

            // Boundary Check (Collision with wall or own tail)
            if (newHead.getX() < 0 || newHead.getX() >= width ||
                newHead.getY() < 0 || newHead.getY() >= height ||
                body.contains(newHead)) {
                gameOver = true;
                return;
            } 

           (body.addFirst(newHead);
            if (newHead.equals(food)) {
                // Eat food
                score++;
            } else {
                body.pollLast(); // Remove tail
            }
        }

        public void setFoodPosition(int x, int y) {
            Point newFood = new Point(x, y);

            if (x < 0 || x >= width ||
                y < 0 || y >= height ||
                body.contains(newFood)) {
                throw new IllegalArgumentException("Invalid position for food");
            } 

           food = new FoodPoint(newPoint.getX(), newY());
        }

       public int getSnakeLength() {
            return body.size();
       }
        
      private static final class FoodPoint extends Point {
                public FoodPoint(final int x, final int y) {
                    super(x,y);
                }
        }   
    }

    public static final class Point {
        public final int x;
        public final int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

       public int getX() {
                return x;
       }

       public int getY() {
                return y;
       }

       @Override 
       public boolean equals(final Object obj) {
                if (obj instanceof Point pointToCompare) {
                    return  (x== pointToCompare.getX()) && 
                                y == pointToCompare.getY());
               }
             return super.equals(obj);
       }

       @Override 
       public int hashCode() {
                return Integer.valueOf(this.x).hashCode() ^ Integer.valueOf(this.y).hashCode() ; 
       }
        
       
    }

    public enum Direction {
        UP,
        DOWN,
        RIGHT,
        LEFT;
    }

    // Utility function to simplify testing and readability in main method (assert statements)
    public static <E> void assert(final E expression, String msg) {
    	if (!expression) {
                throw new IllegalStateException("Failed Assertion :"+msg );
          }
     }
}
// EOF src/main/java/Main.java