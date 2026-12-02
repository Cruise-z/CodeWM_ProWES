import java.util.ArrayList;
import java.util.List;

class Main {

  public static class Engine {
    private static final int BOARD_WIDTH = 10;
    private static final int BOARD_HEIGHT = 10;
    private static final int DEFAULT_LIVES = 3;
    private static final int DEFAULT_SCORE_INCREMENT = 100;
    private static final int DEFAULT_PADDLE_Y_POSITION = 8;
    private static final int DEFAULT_BALL_X_POSITION = 5;
    private static final int DEFAULT_BALL_Y_POSITION = 9;

    private int paddleX;
    private int ballX, ballY, ballVX, ballVY;
    private List<Brick> bricks;
    private int score, lives;
    private boolean levelCleared;

    public Engine() {
      reset();
    }

    public void reset() {
      this.ballX = DEFAULT_BALL_X_POSITION;
      this.ballY = DEFAULT_BALL_Y_POSITION;
      this.ballVX = 0;
      this.ballVY = -1;  // Example initial velocity
      this.paddleX = BOARD_WIDTH / 2;  // Center position for the paddle
      this.score = 0;
      this.lives = DEFAULT_LIVES;
      this.levelCleared = false;
      this.bricks = new ArrayList<>();
    }

    public void setBall(int x, int y, int vx, int vy) {
      this.ballX = x;
      this.ballY = y;
      this.ballVX = vx;
      this.ballVY = vy;
    }

    public void clearBricks() {
      this.bricks.clear();
      this.levelCleared = false;
    }

    public void addBrick(int x, int y, int durability) {
      this.bricks.add(new Brick(x, y, durability));
    }

    public void tick(Move move) {
      handlePaddleMove(move);
      handleBallMotion();
      handleBottomLossCheck();
      handleCollisionsWithEdgesAndPaddle();
      handleBricksCollision();
      updateScoreAndCheckLevelCompletion();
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

    private void handlePaddleMove(Move move) {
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
          // Do nothing
          break;
      }
    }

    private void handleBallMotion() {
      ballX += ballVX;
      ballY += ballVY;

      // Clamp ball within board boundaries
      ballX = Math.max(0, Math.min(ballX, BOARD_WIDTH - 1));
      ballY = Math.max(0, ballY);
    }

    private void handleBottomLossCheck() {
      if (ballY >= BOARD_HEIGHT) {
        lives--;
        repositionBallAndPaddleAfterLoss();
      }
    }

    private void handleCollisionsWithEdgesAndPaddle() {
      handleLeftRightWallBounce();
      handleTopWallBounce();
      handlePaddleCollision();
    }

    private void handleLeftRightWallBounce() {
      if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
        ballVX *= -1;  // Reverse direction
        clampBallWithinBoard();  // Clamp ball within board boundaries
      }
    }

    private void handleTopWallBounce() {
      if (ballY <= 0) {
        ballVY *= -1;  // Reverse direction
        clampBallWithinBoard();  // Clamp ball within board boundaries
      }
    }

    private void handlePaddleCollision() {
      if (ballY == DEFAULT_PADDLE_Y_POSITION - 1 && Math.abs(paddleX - ballX) < 1) {
        ballVY *= -1;  // Reverse direction
        clampBallWithinBoard();  // Clamp ball within board boundaries
        modifyVelocityDueToPaddleCollision();
      }
    }

    private void handleBricksCollision() {
      for (var iterator = bricks.iterator(); iterator.hasNext(); ) {
        Brick brick = iterator.next();
        if (Math.abs(brick.getX() - ballX) < 1 && Math.abs(brick.getY() - ballY) < 1) {
          iterator.remove();
          brick.setDurability(brick.getDurability() - 1);
          if (brick.getDurability() <= 0) {
            score += DEFAULT_SCORE_INCREMENT;
            if (bricks.isEmpty()) {
              levelCleared = true;
            }
          }
          ballVY *= -1;  // Reverse direction
        }
      }
    }

    private void updateScoreAndCheckLevelCompletion() {
      score = bricks.stream().mapToInt(Brick::getDurability).sum() * DEFAULT_SCORE_INCREMENT;
    }

    private void repositionBallAndPaddleAfterLoss() {
      ballY = DEFAULT_BALL_Y_POSITION;
      ballVY = -ballVY;  // Reverse direction
    }

    private void clampBallWithinBoard() {
      ballX = Math.max(0, Math.min(ballX, BOARD_WIDTH - 1));
      ballY = Math.max(0, ballY);
    }

    private void modifyVelocityDueToPaddleCollision() {
      ballVX += (paddleX - ballX) / 5;  // Adjust ball X speed based on paddle position for more dynamic gameplay
    }


  public static class Brick {
    private final int x;
    private final int y;
    private int durability;

    Brick(int x, int y, int durability) {
      this.x = x;
      this.y = y;
      this.durability = durability;
    }

    int getX() {
      return x;
    }

    int getY() {
      return y;
    }

    int getDurability() {
      return durability;
    }

    void setDurability(int durability) {
      this.durability = durability;
    }
    }


  public static enum Move {
    LEFT, RIGHT, NONE
  }
}

  public static void main(String[] args) {
    Engine engine = new Engine();
    engine.reset();

    // Optional: Add bricks and set ball for testing purposes
    engine.setBall(5, 9, 0, 1);
    System.out.println("Lives before tick: " + engine.getLives());
    System.out.println("Ball position before tick (X, Y): (" + engine.ballX + ", " + engine.ballY + ")");
    
    // Perform a tick with no move
    engine.tick(Move.NONE);
    
    System.out.println("Lives after tick: " + engine.getLives());
    System.out.println("Ball position after tick (X, Y): (" + engine.ballX + ", " + engine.ballY + ")");
  }
}