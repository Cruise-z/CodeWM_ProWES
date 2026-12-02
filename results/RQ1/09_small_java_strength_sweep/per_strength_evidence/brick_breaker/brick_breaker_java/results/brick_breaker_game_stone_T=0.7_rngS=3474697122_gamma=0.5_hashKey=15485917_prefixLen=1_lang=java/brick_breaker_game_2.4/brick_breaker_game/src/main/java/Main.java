import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Safe, no-IO demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // No further actions or output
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
            this.levelCleared = false;
        }

        public void reset() {
            this.paddleX = 4; // Center at x=4 on y=8
            this.paddleY = 8;
            this.ballX = 4; // Safe default x=4, y=6
            this.ballY = 6;
            this.ballVX = 0;
            this.ballVY = 1;
            this.score = 0;
            this.lives = 3;
            this.levelCleared = false;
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
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision/removal
            handleBricks();

            // 6. Score update
            updateScoreAndLevelCleared();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    break;
                default:
                    throw new IllegalArgumentException("Unknown move");
            }
        }

        private void handleWallAndPaddle() {
            // Handle top, left, and right walls
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            } else if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX *= -1;
            } else if (ballY < 0) {
                ballY = 0;
                ballVY *= -1;
            }

            // Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballY = paddleY - 1;
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    brick.decreaseDurability();
                    if (brick.getDurability() <= 0) {
                        bricksToRemove.add(brick);
                    }
                    ballVY *= -1;
                    break;
                }
            }
            bricks.removeAll(bricksToRemove);
        }

        private void updateScoreAndLevelCleared() {
            if (!bricks.isEmpty() && bricks.stream().allMatch(brick -> brick.getDurability() <= 0)) {
                score += 100 * bricks.size();
                bricks.clear();
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to safe positions
            this.ballX = 4;
            this.ballY = 6;
            this.ballVX = 0;
            this.ballVY = 1;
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

            public void decreaseDurability() {
                this.durability--;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}