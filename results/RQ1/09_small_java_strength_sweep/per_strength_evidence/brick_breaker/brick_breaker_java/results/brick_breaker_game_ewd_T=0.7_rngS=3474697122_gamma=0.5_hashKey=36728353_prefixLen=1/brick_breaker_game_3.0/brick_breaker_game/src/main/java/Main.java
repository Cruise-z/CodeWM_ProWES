import java.util.ArrayList;
import java.util.List;

public class Main {

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {

        private final int boardWidth = 10;
        private final int boardHeight = 10;
        private final int paddleWidth = 3;
        private final int paddleHeight = 1;
        private final int paddleY = 8;
        private final int paddleDefaultX = 4;

        private final int ballDefaultX = 5;
        private final int ballDefaultY = 7;
        private final int ballDefaultVx = 0;
        private final int ballDefaultVy = 1;

        private final int initialLives = 3;
        private final int scorePerBrick = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVx;
        private int ballVy;
        private List<int[]> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = paddleDefaultX;
            ballX = ballDefaultX;
            ballY = ballDefaultY;
            ballVx = ballDefaultVx;
            ballVy = ballDefaultVy;
            bricks = new ArrayList<>();
            score = 0;
            lives = initialLives;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVx = vx;
            this.ballVy = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            moveBall();

            // 3. Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and Paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision
            handleBricks();

            // 6. Score update
            updateScore();

            // 7. Level completion check
            if (bricks.isEmpty() && levelCleared) {
                reset();
            }
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT) {
                if (paddleX > 0) {
                    paddleX -= 1;
                }
            } else if (move == Move.RIGHT) {
                if (paddleX + paddleWidth < boardWidth) {
                    paddleX += 1;
                }
            }
        }

        private void moveBall() {
            ballX += ballVx;
            ballY += ballVy;
        }

        private void handleWallAndPaddle() {
            // Wall collision
            if (ballX < 0 || ballX >= boardWidth) {
                ballVx *= -1;
            } else if (ballY < 0) {
                ballVy *= -1;
            } else if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + paddleWidth) {
                ballVy *= -1;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    brick[2] -= 1;
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        levelCleared = true;
                        break;
                    }
                }
            }
        }

        private void updateScore() {
            if (levelCleared) {
                score += scorePerBrick;
            }
            levelCleared = false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = paddleDefaultX;
            ballX = paddleX + (paddleWidth / 2);
            ballY = paddleY - 1;
            ballVx = 0;
            ballVy = 1;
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
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Example safe demo: one brick hit
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        System.out.println("After brick hit: Score = " + engine.getScore() +
                           ", Lives = " + engine.getLives() +
                           ", LevelCleared = " + engine.isLevelCleared() +
                           ", Bricks = " + engine.getBrickCount());

        // Example safe demo: ball drop
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);

        System.out.println("After ball drop: Score = " + engine.getScore() +
                           ", Lives = " + engine.getLives() +
                           ", LevelCleared = " + engine.isLevelCleared());
    }
}