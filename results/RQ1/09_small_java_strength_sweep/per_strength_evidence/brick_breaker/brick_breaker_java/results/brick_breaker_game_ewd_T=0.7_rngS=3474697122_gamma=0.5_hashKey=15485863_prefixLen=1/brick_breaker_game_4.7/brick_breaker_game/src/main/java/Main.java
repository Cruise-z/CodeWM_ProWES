public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Safe demo with no IO
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 0;
        private int paddleY = 8;  // Fixed paddle Y
        private int ballX = 0;
        private int ballY = 0;
        private int ballVX = 0;
        private int ballVY = 0;
        private int score = 0;
        private int lives = 0;
        private boolean levelCleared = false;
        private int brickCount = 0;

        private int[][] bricks = new int[boardWidth][boardHeight];
        

        public Engine() {}

        public void reset() {
            paddleX = 0;
            paddleY = 8;  // Fixed paddle Y
            score = 0;
            lives = 3;
            levelCleared = false;
            clearBricks();

            // Safe default for ball
            setBall(5, 0, 0, 0);
            brickCount = 0;
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            for (int i = 0; i < boardWidth; i++) {
                for (int j = 0; j < boardHeight; j++) {
                    bricks[i][j] = 0;
                }
            }
            brickCount = 0;
        }

        public void addBrick(int x, int y, int durability) {
            bricks[x][y] = durability;
            brickCount++;
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            
            handleBottomBoundaryLoss();

            handleWallAndPaddleCollisions();
            
            handleBricksCollisions();
            
            updateScore();
            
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
                    if (paddleX < boardWidth - 1) {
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

        private void handleBottomBoundaryLoss() {
            if (ballY >= boardHeight) {
                lives--;
                if (lives <= 0) {
                    lives = 0;  // Prevent negative lives
                }
                levelCleared = false;
                
                // Reposition ball and paddle after a bottom-boundary loss
                repositionBallAndPaddleAfterLoss();
                
                return;
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightTopWallCollision();
            
            handlePaddleCollision();
        }

        private void handleLeftRightTopWallCollision() {
            if (ballX <= 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            } 
            if (ballY <= 0) {
                ballVY = -ballVY;
            } 
        }

        private void handlePaddleCollision() {
            int ballCenter = ballX;
            int ballBase = ballY;

            int paddleMin = paddleX - 0;  // Paddle width = 1 in this simplified model
            int paddleMax = paddleX + 0;  // Paddle width = 1 in this simplified model

            if (ballBase == boardHeight - 1 && ballCenter >= paddleMin && ballCenter <= paddleMax ) {
                // Simple reflection off the paddle (angle could be more complex if needed)
                ballVY = -ballVY;
                
                // Optional horizontal velocity adjust based on where the paddle hit
                //ballVX += (paddleX - ballX);
            }
        }

        private void handleBricksCollisions() {
            int ballCenter = ballX;
            int ballBase = ballY;

            for (int x = ballCenter - 0; x <= ballCenter + 0; x++) {
                if (x >= boardWidth) continue;
                
                if (x < 0 || ballBase < 0 || ballBase >= boardHeight || bricks[x][ballBase] == 0) {
                    continue;
                }
                
                // Remove brick
                if (x >= 0 && x <= 0 ) {  // Paddle width = 1 in this simplified model
                     bricks[x][ballBase]--;  // Decrease durability
                     if (bricks[x][ballBase] <= 0) {
                          bricks[x][ballBase] = 0;
                         brickCount--;
                         
                     } 
                }
                
                // Simple reflection off the brick
                //ballVY = -ballVY;
                
                // Optional horizontal velocity adjust based on where the brick was struck
                
            } 
        }

        private void updateScore() {
            
            for (int row = 0; row < boardWidth; row++){
                for (int col =0; col < boardHeight ; col++){ 
                     if ( bricks[row][col]<=0 ){
                          score+=100 ;
                     } 
                }
                
            } 
        }

        private void checkLevelCompletion() {
            
             levelCleared = (brickCount == 0 ) ;
            
        }

        private void repositionBallAndPaddleAfterLoss() {
            
             // Simple default positioning, can vary in sophistication
             paddleX = ( boardWidth / 2 );
             paddleY = ( boardHeight - 1 ); 
              setBall((boardWidth / 2), 0, 0, -2); 

            
        }

        private boolean hasBricksRemaining() {
            
            for( int row =0 ;row < boardWidth;row++ ){
                for( int col =0 ; col < boardHeight ; col++ ){
                     if ( bricks[boardWidth ][col ] != 0 ){
                           brickCount ++;
                          return true; 
                     } 
                }
                
            } 
            brickCount =0 ;
            
            levelCleared = true ; 
            return false; 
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

    }


}