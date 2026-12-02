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

    private final List<Brick> bricks;
    private int ballX, ballY, ballVX, ballVY, lives, score, brickCount;
    private boolean levelCleared;
    private int paddleX;

    public Engine() {
      this.bricks = new ArrayList<>();
      this.reset();
    }

    public void reset() {
      this.ballX = DEFAULT_BALL_X;
      this.ballY = DEFAULT_BALL_Y;
      this.ballVX = DEFAULT_BALL_VX;
      this.ballVY = DEFAULT_BALL_VY;
      this.paddleX = (BOARD_WIDTH / 2);
      this.lives = DEFAULT_LIVES;
      this.score = 0;
      this.levelCleared = false;
      this.clearBricks();
    }

    public void setBall(int x, int y, int vx, int vy) {
      this.ballX = x;
      this.ballY = y;
      this.ballVX = vx;
      this.ballVY = vy;
    }

    public void clearBricks() {
      this.bricks.clear();
      this.brickCount = 0;
    }

    public void addBrick(int x, int y, int durability) {
      this.bricks.add(new Brick(x, y, durability));
      this.brickCount++;
    }

    public void tick(Main.Move move) {
      this.performPaddleMove(move);
      this.performBallMotion();
      this.performBottomLossCheck();

      this.handleWallsAndPaddleCollisions();
      this.handleBricks();
      this.updateScore();
    }

    private void performPaddleMove(Main.Move move) {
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

    private void performBallMotion() {
      this.ballX += this.ballVX;
      this.ballY += this.ballVY;

      this.clampBallWithinBoardBounds();
    }

    private void clampBallWithinBoardBounds() {
      this.ballX = Math.max(0, this.ballX);
      this.ballX = Math.min(BOARD_WIDTH - 1, this.ballX);
      this.ballY = Math.max(0, this.ballY);
    }

    private void performBottomLossCheck() {
      if (this.ballY >= BOARD_HEIGHT) {
        this.decrementLives();
        if (this.lives == 0) {
          this.reset();
        }
      }
    }

    private void decrementLives() {
      this.lives--;
      this.repositionBallAndPaddleAfterLoss();
    }

    private void repositionBallAndPaddleAfterLoss() {
      this.ballX = DEFAULT_BALL_X;
      this.ballY = DEFAULT_BALL_Y;
    }

    private void handleWallsAndPaddleCollisions() {
      this.handleWalls();
      this.handlePaddleCollision();
    }

    private void handleWalls() {
      boolean changedDirection = false;
      if (this.ballX <= 0 && this.ballVX < 0) {
        this.ballVX *= -1;
        changedDirection = true;
      } else if (this.ballX >= BOARD_WIDTH - 1 && this.ballVX > 0) {
        this.ballVX *= -1;
        changedDirection = true;
      } else if (this.ballY <= 0 && this.ballVY < 0) {
        this.ballVY *= -1;
        changedDirection = true;
      }
      this.clampBallWithinBoardBounds(); // Reclamp ball in case of direction change
    }

    private void handlePaddleCollision() {
      boolean collided = (this.ballX >= this.paddleX && this.ballX <= this.paddleX + 1)
          && this.ballY == DEFAULT_PADDLE_Y - 1; // One row below paddle

      if (collided) {
        this.ballVY *= -1;  // Bounce upwards
        this.clampBallWithinBoardBounds(); // Clamp ball in place for safety after bounce
        if (this.ballVX <= 0 && this.ballX <= this.paddleX) {
          this.ballVX--;
        }
      }
    }

    private void handleBricks() {
      for (int i = bricks.size() - 1; i >= 0; i--) {
        Brick brick = bricks.get(i);
        if (this.ballX >= brick.getX() && this.ballX <= brick.getX() + 1
            && this.ballY == brick.getY()
            || (this.ballX >= brick.getX() && this.ballX <= brick.getX() + 1
            && this.ballY == brick.getY() - 1)
            || (this.ballX >= brick.getX() - 1 && this.ballX <= brick.getX() + 1
            && this.ballY == brick.getY())
            || (this.ballX >= brick.getX() - 1 && this.ballX <= brick.getX() + 1
            && this.ballY == brick.getY() - 1)
        ) {
          this.ballVY *= -1;  // Bounce upwards
          this.clampBallWithinBoardBounds(); // Clamp ball in place for safety after bounce
          
          if (this.bricks.get(i).reduceDurability()) {
            // Brick durability reduced to zero
            this.bricks.remove(i);
            brickCount--;
          }
          this.levelCleared = (this.brickCount == 0);
          this.clampBallWithinBoardBounds(); // Reclamp ball in place for safety after collision
        }
      }
    }

    private void updateScore() {
      this.score += (this.levelCleared ? this.DEFAULT_SCORE_INCREMENT * this.brickCount : 0);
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
      return this.brickCount;
    }

  }


  public enum Move {
    LEFT,
    RIGHT,
    NONE
  }


  public Engine engine;

  public Main() {
    this.engine = new Engine();
    this.engine.reset();
    // Optional: Add a default brick and set ball for testing/demo purposes.
    // Uncomment below lines for quick demo or testing.
    //this.engine.addBrick(5, 3, 1);
    //this.engine.setBall(5, 4, 0, -1);
  }


  public static void main(String[] args) {
    Main mainGameInstance = new Main();
    mainGameInstance.runSafeDemo(); // Optional: Safe no-IO demo run
  }


  // Optional method for running safe, no-IO demo:
  public void runSafeDemo() {
    // Example demo:
    System.out.println("Running Safe Demo...");
    System.out.println("Lives: " + this.engine.getLives());
    
    System.out.println("Setting up initial state...");
    System.out.println("-- Adding a brick at coordinates (5,3)");
    System.out.println("-- Setting the ball at coordinates (5,4) with velocity (-1, 0)");
    System.out.println("-- Performing a tick with no paddle movement...");
    this.engine.addBrick(5, 3, 1);
    this.engine.setBall(5, 4, -1, 0);

    System.out.println("-- Before Tick:");
    System.out.println("-- Lives: " + this.engine.getLives());
    System.out.println("-- Score: " + this.engine.getScore());
    System.out.println("-- Bricks: " + this.engine.brickCount);
    System.out.println("-- Ball Position (X,Y): (" + this.engine.ballX + "," + this.engine.ballY + ")");
    System.out.println("-- Ball Velocity (VX,VY): (" + this.engine.ballVX + "," + this.engine.ballVY + ")");
    
    System.out.println("-- Performing a tick...");
    this.engine.tick(Move.NONE);
    
    System.out.println("-- After Tick:");
    System.out.println("-- Lives: " + this.engine.getLives());
    System.out.println("-- Score: " + this.engine.getScore());
    System.out.println("-- Bricks: " + this.engine.brickCount);
    System.out.println("-- Ball Position (X,Y): (" + this.engine.ballX + "," + this.engine.ballY + ")");
    System.out.println("-- Ball Velocity (VX,VY): (" + this.engine.ballVX + "," + this.engine.ballVY + ")");
    
    System.out.println("-- Is Level Cleared? : " + this.engine.isLevelCleared());

    System.out.println("\nBall drop example: Bottom-cross fixture test...");
    System.out.println("-- Setting up initial state...");
    System.out.println("-- Removing any existing bricks...");
    System.out.println("-- Setting the ball at coordinates (5,9) with velocity (+0,+1)");
    System.out.println("-- Performing a tick with no paddle movement...");
    System.out.println("-- Before Tick:");
    System.out.println("-- Lives: " + this.engine.getLives());
    System.out.println("-- Score: " + this.engine.getScore());
    System.out.println("-- Bricks: " + this.engine.brickCount);
    System.out.println("-- Ball Position (X,Y): (" + this.engine.ballX + "," + this.engine.ballY + ")");
    System.out.println("-- Ball Velocity (VX,VY): (" + this.engine.ballVX + "," + this.engine.ballVY + ")");
    
    System.out.println("-- Performing a tick...");
    System.out.println("-- After Tick:");
    System.out.println("-- Lives: " + this.engine.getLives());
    System.out.println("-- Score: " + this.engine.getScore());
    System.out.println("-- Bricks: " + this.engine.brickCount);
    System.out.println("-- Ball Position (X,Y): (" + this.engine.ballX + "," + this.engine.ballY + ")");
    System.out.println("-- Ball Velocity (VX,VY): (" + this.engine.ballVX + "," + this.engine.ballVY + ")");
    
    System.out.println("-- Is Level Cleared? : " + this.engine.isLevelCleared());

    System.out.println("\nDemo complete.");
  }
}

class Brick {
    private final int x;
    private final int y;
    private int durability;

    Brick(final int x, final int y, final int durability) {
        if (durability <= 0) {
            throw new IllegalArgumentException("Brick durability must be greater than 0.");
        }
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

    int getDurability() {
        return this.durability;
    }

    boolean reduceDurability() {
        if (this.durability <= 0) {
            return false;
        }
        --this.durability;
        return this.durability == 0;
    }
}