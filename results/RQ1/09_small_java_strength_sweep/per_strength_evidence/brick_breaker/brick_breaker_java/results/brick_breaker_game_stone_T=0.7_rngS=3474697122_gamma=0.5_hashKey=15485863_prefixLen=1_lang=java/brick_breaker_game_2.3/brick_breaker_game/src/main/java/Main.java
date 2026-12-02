import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int SCORE_PER_BRICK = 100;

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
            this.boardWidth = BOARD_WIDTH;
            this.boardHeight = BOARD_HEIGHT;
            this.paddleX = 0;
            this.paddleY = 0;
            this.ballX = 0;
            this.ballY = 0;
            this.ballVX = 0;
            this.ballVY = 0;
            this.bricks = new ArrayList<>();
            this.score = 0;
            this.lives = 0;
            this.levelCleared = false;
        }

        public void reset() {
            this.paddleX = boardWidth / 2;
            this.paddleY = boardHeight - 1;
            this.ballX = boardWidth / 2;
            this.ballY = boardHeight - 2;
            this.ballVX = 0;
            this.ballVY = 0;
            this.bricks.clear();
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
            levelCleared = false;

            // 1) Paddle move
            handlePaddleMove(move);

            // 2) Ball motion
            advanceBall();

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();

            // 5) Brick collision/removal
            handleBricks();

            // 6) Score update
            updateScore();
        }

        private void handlePaddleMove(Move move) {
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
                    // Do nothing
                    break;
            }
        }

        private void advanceBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleWallAndPaddleCollisions() {
            // Left wall collision
            if (ballX <= 0) {
                ballX = 0;
                ballVX = -ballVX;
            }

            // Right wall collision
            if (ballX >= boardWidth - 1) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }

            // Top wall collision
            if (ballY <= 0) {
                ballY = 0;
                ballVY = -ballVY;
            }

            // Paddle collision
            if (ballY == boardHeight - 2 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballY = boardHeight - 3;
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.reduceDurability();
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        brickRemoved = true;
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void updateScore() {
            score += (levelCleared ? bricks.size() : 0) * SCORE_PER_BRICK;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = boardWidth / 2;
            ballY = boardHeight - 2;
            ballVX = 0;
            ballVY = 0;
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

            public void reduceDurability() {
                this.durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}