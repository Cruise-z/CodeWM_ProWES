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
    private int score, lives, brickCount;
    private boolean levelCleared;

    public Engine() {
      this.reset();
    }

    public void reset() {
      this.paddleX = BOARD_WIDTH / 2;
      this.ballX = DEFAULT_BALL_X_POSITION;
      this.ballY = DEFAULT_BALL_Y_POSITION;
      this.ballVX = 0;
      this.ballVY = -1;  // Example initial velocity
      this.clearBricks();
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
      this.bricks = new ArrayList<>();
      this.brickCount = 0;
    }

    public void addBrick(int x, int y, int durability) {
      this.bricks.add(new Brick(x, y, durability));
      this.brickCount++;
    }

    public void tick(Main.Move move) {
      this.performPaddleMove(move);
      this.performBallMotion();
      this.performLossCheck();

      this.performWallAndPaddleCollision();
      this.performBricksCollision();
    }

    private void performPaddleMove(Main.Move move) {
      switch (move) {
        case LEFT:
          this.paddleX = Math.max(0, this.paddleX - 1);
          break;
        case RIGHT:
          this.paddleX = Math.min(BOARD_WIDTH - 1, this.paddleX + 1);
          break;
        case NONE:
        default:
          // No move
          break;
      }
    }

    private void performBallMotion() {
      this.ballX += this.ballVX;
      this.ballY += this.ballVY;

      this.ballX = Math.max(0, this.ballX);
      this.ballX = Math.min(BOARD_WIDTH - 1, this.ballX);

      this.ballVY = (this.ballY == BOARD_HEIGHT) ? this.ballVY : this.ballVY;  // Simplified to prevent out-of-bounds Y
    }

    private void performLossCheck() {
      if (this.ballY >= BOARD_HEIGHT) {
        this.decrementLives();
        if (this.lives == 0) {
          this.reset();
        }
      }
    }

    private void decrementLives() {
      this.lives--;
      this.ballX = DEFAULT_BALL_X_POSITION;
      this.ballY = DEFAULT_BALL_Y_POSITION;
    }

    private void performWallAndPaddleCollision() {
      this.performTopWallCollision();
      this.performHorizontalWallAndPaddleCollision();
    }

    private void performTopWallCollision() {
      if (this.ballY <= 0 && this.ballVY < 0) {
        this.ballVY = -this.ballVY;  // Reflect off the top wall
        this.ballY = -this.ballY;     // Adjust ballY to ensure correct reflection position
      }
    }

    private void performHorizontalWallAndPaddleCollision() {
      boolean paddleHit = (this.ballX >= this.paddleX && this.ballX <= this.paddleX && this.ballY == DEFAULT_PADDLE_Y_POSITION);
      boolean leftBoundaryHit = (this.ballX <= 0 && this.ballVX <= 0);
      boolean rightBoundaryHit = (this.ballX >= BOARD_WIDTH - 1 && this.ballVX >= 0);

      this.ballVX *= (paddleHit || leftBoundaryHit || rightBoundaryHit ? -1 : 1);
    }

    private void performBricksCollision() {
      for (var it = bricks.iterator(); it.hasNext();) {
        Brick brick = it.next();
        if (this.ballX >= brick.getX() && this.ballX <= brick.getX() && this.ballY == brick.getY()) {
          this.ballVY = -ballVY;  // Reflect off the brick
          this.ballY--;            // Adjust ballY to ensure correct reflection position
          
          if (--brick.getDurability() <= 0) {
            it.remove();
            brickCount--;
            score += DEFAULT_SCORE_INCREMENT;
            if (this.brickCount == 0) {
              levelCleared = true;
            }
          }
          break;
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
      return brickCount;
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
      return x;
    }

    int getY() {
      return y;
    }

    int getDurability() {
      return durability;
    }

    void decreaseDurability(final int amount) {
      this.durability = durability - amount;
    }
  
    int reduceDurability(final int amount) {
      this.durability = durability - amount;
      this.durability = (durability < 0 ? 0 : durability);
      return this.durability;        
    }    

    int reduceDurabilityByOne() {
      this.durability = durability - 1;        
      this.durability = (durability < 0 ? 0 : durability);
      return this.durability;        
    }    

    int reduceDurabilityByOneUntilZero() {
      this.durability = (durability > 0 ? --durability : durability);
      this.durability = (durability < 0 ? 0 : durability);
      return this.durability;        
    }    


  }
}

    public enum Move { LEFT, RIGHT, NONE }

  public static void main(String[] args) {
    Engine engine = new Engine();
    engine.reset();
    engine.setBall(5, 5, 0, -1);
    engine.addBrick(5, 5, 1);
    for (int i = 0; i < 12; ++i) {
      engine.tick(Move.RIGHT);
    }
    System.out.println("Score: " + engine.getScore());
    System.out.println("Lives remaining: " + engine.getLives());
    System.out.println("Level cleared?: " + engine.isLevelCleared());
    System.out.println("# of bricks left: " + engine.getBrickCount());    
  }
}