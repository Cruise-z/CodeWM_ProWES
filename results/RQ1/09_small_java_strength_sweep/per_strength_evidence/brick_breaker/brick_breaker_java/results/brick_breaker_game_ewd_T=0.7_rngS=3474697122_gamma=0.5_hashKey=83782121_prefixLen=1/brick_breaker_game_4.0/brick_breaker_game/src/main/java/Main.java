import java.util.ArrayList;
import java.util.List;

class Main {

  public static class Engine {
    private static final int BOARD_WIDTH = 10;
    private static final int BOARD_HEIGHT = 10;
    private static final int DEFAULT_LIVES = 3;
    private static final int DEFAULT_SCORE_INCREMENT = 100;
    private static final int DEFAULT_PADDLE_Y = 8;
    private static final int DEFAULT_BALL_X = 5;
    private static final int DEFAULT_BALL_Y = DEFAULT_PADDLE_Y - 1;
    private static final int DEFAULT_BALL_VX = 0;
    private static final int DEFAULT_BALL_VY = -1;

    private int paddleX;
    private final int paddleY = DEFAULT_PADDLE_Y;
    private int ballX;
    private int ballY;
    private int ballVX;
    private int ballVY;
    private List<int[]> bricks; // Each brick is stored as an array [x, y, durability]
    private int score;
    private int lives;
    private boolean levelCleared;

    public Engine() {
      this.reset();
    }

    public void reset() {
      this.paddleX = BOARD_WIDTH / 2; // Center of board
      this.ballX = DEFAULT_BALL_X;
      this.ballY = DEFAULT_BALL_Y;
      this.ballVX = DEFAULT_BALL_VX;
      this.ballVY = DEFAULT_BALL_VY;
      this.bricks = new ArrayList<>();
      this.score = 0;
      this.lives = DEFAULT_LIVES;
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
      this.levelCleared = false;
    }

    public void addBrick(int x, int y, int durability) {
      this.bricks.add(new int[]{x, y, durability});
    }

    public void tick(Main.Move move) {
      this.movePaddle(move);
      this.moveBall();
      this.handleBottomLoss();
      this.handleWallsAndPaddleCollision();
      this.handleBricksCollision();
      this.updateScoreAndLevelCompletion();
    }

    private void movePaddle(Move move) {
      switch (move) {
        case LEFT:
          if (this.paddleX > 0) {
            this.paddleX--;
          }
          break;
        case RIGHT:
          if (this.paddleX < BOARD_WIDTH - 1) {
            this.paddleX++;
          }
          break;
        case NONE:
        default:
          // No move
          break;
      }
    }

    private void moveBall() {
      this.ballX += this.ballVX;
      this.ballY += this.ballVY;
    }

    private void handleBottomLoss() {
      if (this.ballY >= BOARD_HEIGHT) {
        this.decrementLives();
        if (this.lives == 0) {
          this.reset();
        } else {
          this.repositionBallAndPaddleAfterLoss();
        }
      }
    }

    private void handleWallsAndPaddleCollision() {
      this.handleLeftWallAndRightWallCollision();
      this.handleTopWallCollision();
      this.handlePaddleCollision();
    }

    private void handleLeftWallAndRightWallCollision() {
      if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
        this.ballVX *= -1;  // Reverse direction
        if (this.ballX <= 0) {
          this.ballX = 1;  // Adjust ball X to stay on board
        } else {
          this.ballX = BOARD_WIDTH - 2;
        }
      }
    }

    private void handleTopWallCollision() {
      if (this.ballY <= 0) {
        this.ballVY *= -1;  // Reverse direction
        if (this.ballY <= 0) {
          this.ballY = 1;  // Adjust ball Y to stay on board
        }
      }
    }

    private void handlePaddleCollision() {
      if (this.ballY == BOARD_HEIGHT - 1 && Math.abs(paddleX - ballX) < 1) {
        if (this.ballVY < 0) {
          this.ballVY *= -1;  // Reverse direction
        }
      }
    }

    private void handleBricksCollision() {
      for (int i = bricks.size() - 1; i >= 0; i--) {
        int[] brick = bricks.get(i);
        if (this.ballX == brick[0] && this.ballY == brick[1]) {
          this.ballVY *= -1;  // Reverse direction
          if (brick[2] > 1) {
            brick[2]--;
          } else {
            bricks.remove(i);
            if (bricks.isEmpty()) {
              levelCleared = true;
            }
          }
          this.score += DEFAULT_SCORE_INCREMENT;
          break;
        }
      }
    }

    private void updateScoreAndLevelCompletion() {
      // score and levelCleared updates happen during collision handler
    }

    private void decrementLives() {
      this.lives--;
      this.levelCleared = false;
    }

    private void repositionBallAndPaddleAfterLoss() {
      this.ballX = DEFAULT_BALL_X;
      this.ballY = DEFAULT_BALL_Y;
      this.ballVX = DEFAULT_BALL_VX;
      this.ballVY = DEFAULT_BALL_VY;
    }

    public int getScore() {
      return this.score;
    }

    public int getLives() {
      return this.lives;
    }

    public boolean isLevelCleared() {
      return this.levelCleared;
    }

    public int getBrickCount() {
      return this.bricks.size();
    }
  }

  public enum Move {
    LEFT, RIGHT, NONE
  }

  public static void main(String[] args) {
    Engine engine = new Engine();
    engine.reset();
    // Optional: Perform a single safe demo to ensure everything is working
    engine.setBall(5, 9, 0, 1);
    engine.tick(Move.NONE);
    System.out.println("Main returns normally without exceptions.");
  }
}