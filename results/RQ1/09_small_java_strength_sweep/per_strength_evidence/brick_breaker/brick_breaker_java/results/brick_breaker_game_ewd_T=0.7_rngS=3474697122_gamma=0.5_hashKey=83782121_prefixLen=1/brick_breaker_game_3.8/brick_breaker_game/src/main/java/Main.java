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
      this.handleWallAndPaddleCollisions();
      this.handleBricks();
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
        if (this.lives > 0) {
          this.lives--;
          this.repositionBallAndPaddleAfterLoss();
        }
      }
    }

    private void handleWallAndPaddleCollisions() {
      boolean collidedTopWall = (this.ballY <= 0 && this.ballVY < 0);
      boolean collidedLeftWall = (this.ballX <= 0 && this.ballVX < 0);
      boolean collidedRightWall = (this.ballX >= BOARD_WIDTH - 1 && this.ballVX > 0);

      boolean collidedPaddle = (this.ballX >= this.paddleX && this.ballX <= this.paddleX + 1)
          && this.ballY == (this.paddleY - 1)
          && this.ballVY > 0;

      if (collidedTopWall) {
        this.ballVY = -this.ballVY;
      }
      if (collidedPaddle) {
        this.ballVY = -this.ballVY;  // Reverse direction
        if (this.ballX == this.paddleX) {
          this.ballVX = -1;  // Left edge of paddle
        } else {
          this.ballVX = +1;  // Right edge of paddle
        }
      }
      if (collidedLeftWall) {
        this.ballVX = -this.ballVX;  // Reflect off the left boundary
      }
      if (collidedRightWall) {
        this.ballVX = -this.ballVX;  // Reflect off the right boundary
      }
    }

    private void handleBricks() {
      boolean brickRemoved = false;
      for (int i = 0; i < this.bricks.size(); i++) {
        int[] brick = bricks.get(i);
        if (this.ballX >= brick[0] && this.ballX <= brick[0] + 1
            && this.ballY == brick[1] + 1
            && this.ballVY < 0) {
          // Hit from below
          this.ballVY = -this.ballVY;  // Reflect upwards
          brick[2] -= 1;  // Decrease durability
          if (brick[2] <= 0) {
            // Brick broken
            this.bricks.remove(i);
            i--; // Adjust index after removal
            brickRemoved = true;
            score += DEFAULT_SCORE_INCREMENT;
            if (this.bricks.size() == 0) {
              levelCleared = true;
            }
          }
          break;
        }
      }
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
    // Optional: Safe demo - clearBricks(), setBall(...), tick(...)
    // Example demo:
    engine.setBall(5, 9, 0, 1);
    engine.tick(Move.NONE);
    System.out.println("Lives remaining: " + engine.getLives());
    System.out.println("Level cleared?: " + engine.isLevelCleared());
  }
}