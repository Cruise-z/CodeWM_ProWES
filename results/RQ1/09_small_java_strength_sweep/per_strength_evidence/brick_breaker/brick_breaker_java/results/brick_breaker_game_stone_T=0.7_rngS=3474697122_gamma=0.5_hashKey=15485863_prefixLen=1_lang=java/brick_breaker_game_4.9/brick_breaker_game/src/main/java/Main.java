public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Safe demo: clearBricks(), setBall(x,y,vx,vy), tick(Move)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int DEFAULT_PADDLE_X = 5;
        private static final int DEFAULT_PADDLE_Y = 8;
        private static final int DEFAULT_BALL_X = 5;
        private static final int DEFAULT_BALL_Y = 7;
        private static final int DEFAULT_BALL_VX = 0;
        private static final int DEFAULT_BALL_VY = 1;
        private static final int BRICK_REMOVE_POINTS = 100;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private java.util.List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = DEFAULT_PADDLE_X;
            paddleY = DEFAULT_PADDLE_Y;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks = new java.util.ArrayList<>();
            setBall(DEFAULT_BALL_X, DEFAULT_BALL_Y, DEFAULT_BALL_VX, DEFAULT_BALL_VY);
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
            movePaddle(move);
            moveBall();
            
            if (handleBallBottom()) {
                return;
            }
            
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            
            checkLevelCompletion();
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
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private boolean handleBallBottom() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                    return true;
                }
                levelCleared = false;
                return true;
            }
            return false;
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightWalls();
            handleTopWall();
            handlePaddleCollision();
        }

        private void handleLeftRightWalls() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
        }

        private void handleTopWall() {
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == BOARD_HEIGHT - 2 && ballX >= paddleX && ballX <= paddleX + 1) {
                if (ballY + ballVY > paddleY) {
                    ballVY = -ballVY;
                }
            }
        }

        private void handleBricksCollisions() {
            for (java.util.Iterator<Brick> it = bricks.iterator(); it.hasNext(); ) {
                Brick brick = it.next();
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.removeDurability() <= 0) {
                        it.remove();
                    }
                    ballVY = -ballVY;
                    score += BRICK_REMOVE_POINTS;
                    return;
                }
            }
        }

        private void checkLevelCompletion() {
            levelCleared = (getBrickCount() == 0);
        }

        private void repositionBallAndPaddleAfterLoss() {
            setBall(DEFAULT_BALL_X, DEFAULT_BALL_Y, DEFAULT_BALL_VX, DEFAULT_BALL_VY);
            paddleX = DEFAULT_PADDLE_X;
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

            public int removeDurability() {
                return --durability;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}