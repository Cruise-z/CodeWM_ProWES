import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Safe demo: clear bricks, set ball, tick with no move
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
        // Ensure the engine returns to a safe state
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
            boardWidth = 10;
            boardHeight = 10;
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5; // Centered paddle at y=8
            paddleY = 8;
            ballX = 5; // Safe default ball position
            ballY = 5;
            ballVX = 1;
            ballVY = 1;
            bricks.clear();
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1) Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall collisions
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // 5) Paddle collisions
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }

            // 6) Brick collisions
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && ballX >= brick.x && ballX <= brick.x + 1) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(brick);
                        brickRemoved = true;
                        break;
                    }
                }
            }

            // 7) Update score
            if (brickRemoved) {
                score += 100;
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
            }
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

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to safe default positions
            ballX = 5;
            ballY = 5;
            ballVX = 1;
            ballVY = 1;
            paddleX = 5;
            paddleY = 8;
        }

        private static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}