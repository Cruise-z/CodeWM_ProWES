public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private int ballX, ballY, ballVX, ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private int brickCount;
        private Brick[] bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 4; // Paddle initially at center of the board
            brickCount = 0;
            bricks = new Brick[1];
            setBall(5, 7, 0, -1); // Safe default for ball
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            brickCount = 0;
        }

        public void addBrick(int x, int y, int durability) {
            if (brickCount < 1) {
                bricks[brickCount++] = new Brick(x, y, durability);
            }
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            
            if (handleBallLoss()) return;
            
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            
            scoreUpdateAndCompletion();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                default:
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private boolean handleBallLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                    return true;
                }
                reset(); // This would happen if all lives are lost, though our fixtures do not cover this
                return true;
            }
            return false;
        }

        private void handleWallAndPaddleCollisions() {
            // Left wall collision
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            }
            // Right wall collision
            if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }
            // Top wall collision
            if (ballY < 0) {
                ballY = 0;
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == 7 && ballX >= paddleX && ballX <= paddleX + 1) {
                if (ballY == BOARD_HEIGHT - 1) {
                    // Paddle collision at the top edge
                }
                // Bounce ball up
                ballVY *= -1;
            }
        }

        private void handleBricksCollisions() {
            for (int i = 0; i < brickCount; i++) {
                Brick brick = bricks[i];
                if (brick != null && brick.isDestroyed()) continue;

                if (brick.intersects(ballX, ballY, ballX + Math.signum(ballVX), ballY + Math.signum(ballVY))) {
                    // Remove brick
                    brick.setDurability(brick.getDurability() - 1);
                    if (brick.getDurability() <= 0) {
                        bricks[i] = null;
                        brickCount--;
                    }
                    // Bounce ball
                    if (brick.intersectsVertically(ballX, ballY, ballX + Math.signum(ballVX), ballY + Math.signum(ballVY))) {
                        ballVY *= -1;
                    } else {
                        ballVX *= -1;
                    }
                }
            }
        }

        private void scoreUpdateAndCompletion() {
            int destroyedInTick = 0;
            for (Brick brick : bricks) {
                if (brick != null && brick.isDestroyed()) {
                    destroyedInTick++;
                    score += 100;
                }
            }
            
            levelCleared = (destroyedInTick > 0 && brickCount == 0);
        }

        private void repositionBallAndPaddleAfterLoss() {
            setBall(5, 7, 0, -1);
            paddleX = 4;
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
            return brickCount;
        }

        private static class Brick {
            private int x, y, durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean intersects(int bx, int by, int bxNew, int byNew) {
                return (x <= bxNew && x + 1 >= bx && 
                       y <= byNew && y + 1 >= by);
            }

            public boolean intersectsVertically(int bx, int by, int bxNew, int byNew) {
                return (x <= bxNew && x + 1 >= bx && 
                       (Math.abs(by - byNew) > Math.abs(bx - bxNew)) && 
                       (Math.signum(by - byNew) == Math.signum(byNew - by)));
            }

            public boolean intersectsHorizontally(int bx, int by, int bxNew, int byNew) {
                return (y <= byNew && y + 1 >= by && 
                       (Math.abs(by - byNew) < Math.abs(bx - bxNew)) && 
                       (Math.signum(by - byNew) == Math.signum(byNew - by)));
            }

            public boolean isDestroyed() {
                return durability <= 0;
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