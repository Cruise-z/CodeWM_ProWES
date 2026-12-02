import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Safe demo: clear bricks, set ball, perform a tick with no move
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // Assert state after demo
        System.out.println("Score: " + engine.getScore()); // Should be 100
        System.out.println("Lives: " + engine.getLives()); // Should be 3
        System.out.println("Level Cleared: " + engine.isLevelCleared()); // Should be true
        System.out.println("Brick Count: " + engine.getBrickCount()); // Should be 0
    }

    public static class Engine {
        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            this.boardWidth = 10;
            this.boardHeight = 10;
            this.bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.score = 0;
            this.lives = 3;
            this.levelCleared = false;
            this.paddleX = 5; // Centered paddle at y=8
            this.paddleY = 8;
            this.ballX = 5; // Safe default position
            this.ballY = 5;
            this.ballVX = 1;
            this.ballVY = 1;
            this.bricks.clear();
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
        }

        public void clearBricks() {
            this.bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            this.bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1) Handle paddle movement
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }

            // 2) Update ball position
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom boundary check (y >= 10)
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collision handling
            handleWallAndPaddle();

            // 5) Handle brick collision
            boolean brickRemoved = handleBricks();
            if (brickRemoved) {
                levelCleared = bricks.isEmpty();
            }

            // 6) Update score
            if (brickRemoved) {
                score += 100;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to safe default after life loss
            this.ballX = 5;
            this.ballY = 5;
            this.ballVX = 1;
            this.ballVY = 1;
            this.paddleX = 5;
            this.paddleY = 8;
        }

        private void handleWallAndPaddle() {
            // Left and right wall collision
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }

            // Top wall collision
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.setDurability(brick.getDurability() - 1);
                    if (brick.getDurability() <= 0) {
                        bricks.remove(brick);
                        brickRemoved = true;
                    }
                }
            }
            return brickRemoved;
        }

        public int getScore() {
            return score;
        }

        public int getLives() {
            return lives;
        }

        public boolean isLevelCleared() {
            return levelCleared;
        }

        public int getBrickCount() {
            return bricks.size();
        }

        private static class Brick {
            private int x;
            private int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int getDurability() {
                return durability;
            }

            public void setDurability(int durability) {
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}