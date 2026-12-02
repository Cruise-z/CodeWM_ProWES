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
      this.paddleX = BOARD_WIDTH / 2;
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
    }

    public void addBrick(int x, int y, int durability) {
      this.bricks.add(new Brick(x, y, durability));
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

    public void tick(Main.Move move) {
      handlePaddleMove(move);
      handleBallMotion();
      handleBottomLoss();

      if (this.lives == 0) {
        return;  // No further processing if player loses all lives
      }

      handleCollisionsWithWallOrPaddle();
      handleBricks();
      updateScores();
    }

    private void handlePaddleMove(Main.Move move) {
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
      this.ballX += this.ballVX;
      this.ballY += this.ballVY;

      // Bounce off vertical walls
      if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
        this.ballVX *= -1;  // Reverse direction
        return;  // No additional checks needed
      }
      // Bounce off the top wall
      else if (this.ballY <= 0 && this.ballVY < 0) {
        this.ballVY *= -1;  // Reverse direction
        return;  // No additional checks needed
      }
    }

    private void handleBottomLoss() {
      if (this.ballY >= BOARD_HEIGHT) {
        --this.lives;  // Decrease life count
        repositionBallAndPaddleAfterLoss();
        return;  // No additional checks needed
      }
    }

    private void handleCollisionsWithWallOrPaddle() {
      // Bounce off paddle, at fixed Y-coordinate 8
      if (this.ballY == DEFAULT_PADDLE_Y_POSITION - 1 && this.ballVY > 0 && this.ballX >= paddleX && this.ballX <= paddleX) {
        this.ballVY *= -1;  // Reverse direction
        return;  // No additional checks needed
      }
    }

    private void handleBricks() {
      this.levelCleared = true;
      for (var it = bricks.iterator(); it.hasNext(); ) {
        Brick brick = it.next();
        if (this.ballX >= brick.getX() && this.ballX <= brick.getX() && this.ballY == brick.getY()) {
          if (brick.reduceDurability()) {
            it.remove();
            score += DEFAULT_SCORE_INCREMENT;
            return;  // Brick was destroyed in current tick, level might be completed
          }
          this.ballVY *= -1;  // Reverse direction
        }
      }
      this.levelCleared = bricks.isEmpty();
    }

    private void updateScores() {
      this.score += DEFAULT_SCORE_INCREMENT * this.bricks.size();  // Increment score based on brick removal
    }

    private void repositionBallAndPaddleAfterLoss() {
      this.ballX = DEFAULT_BALL_X_POSITION;
      this.ballY = DEFAULT_BALL_Y_POSITION;
    }
  }

  public enum Move {
    LEFT, RIGHT, NONE
  }

  public static class Brick {
    private final int x;
    private final int y;
    private int durability;

    Brick(final int x, final int y, final int durability) {
      this.x = x;
      this.y = y;
      this.durability = durability;
    }

    int getX() {
      return this.x;
    }

    int getY() {
      return this.y;
    }

    boolean reduceDurability() {
      this.durability = Math.max(0, this.durability - 1);
      return this.durability == 0;
    }
  }

  public static void main(String[] args) {
    Engine engine = new Engine();
    engine.reset();
    engine.setBall(5, 9, 0, 1);
    for (int i = 0; i < 1; ++i) {
      engine.tick(Move.NONE);
    }
    System.out.println("Lives remaining: " + engine.getLives());
    System.out.println("Level cleared: " + engine.isLevelCleared());
  }
}