/**
 * Game class that manages the overall game state and logic.
 * This class coordinates the paddle, ball, and bricks in the game.
 */
public class Game {
  /** The paddle object that the player controls. */
  private Paddle paddle;
  
  /** The ball object that bounces around the screen. */
  private Ball ball;
  
  /** Array of bricks that the player needs to break. */
  private Brick[] bricks;
  
  /** Width of the game window. */
  private static final int WINDOW_WIDTH = 800;
  
  /** Height of the game window. */
  private static final int WINDOW_HEIGHT = 600;
  
  /** Number of bricks per row. */
  private static final int BRICKS_PER_ROW = 10;
  
  /** Number of rows of bricks. */
  private static final int BRICK_ROWS = 5;
  
  /** Width of each brick. */
  private static final int BRICK_WIDTH = 75;
  
  /** Height of each brick. */
  private static final int BRICK_HEIGHT = 20;
  
  /** Vertical spacing between bricks. */
  private static final int BRICK_SPACING = 5;
  
  /** Initial x position of the paddle. */
  private static final int PADDLE_START_X = 350;
  
  /** Initial y position of the paddle. */
  private static final int PADDLE_START_Y = 550;
  
  /** Initial x position of the ball. */
  private static final int BALL_START_X = 400;
  
  /** Initial y position of the ball. */
  private static final int BALL_START_Y = 300;
  
  /** Initial horizontal velocity of the ball. */
  private static final int BALL_INITIAL_DX = 3;
  
  /** Initial vertical velocity of the ball. */
  private static final int BALL_INITIAL_DY = -3;
  
  /**
   * Initializes the game components including paddle, ball, and bricks.
   */
  public Game() {
    this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y);
    this.ball = new Ball(BALL_START_X, BALL_START_Y, BALL_INITIAL_DX, BALL_INITIAL_DY);
    
    // Initialize bricks array
    this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
    
    // Create bricks in a grid pattern
    int startX = 50;
    int startY = 50;
    for (int row = 0; row < BRICK_ROWS; row++) {
      for (int col = 0; col < BRICKS_PER_ROW; col++) {
        int index = row * BRICKS_PER_ROW + col;
        int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
        int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
        this.bricks[index] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
      }
    }
  }
  
  /**
   * Starts the game by initializing and running the main game loop.
   */
  public void start() {
    // Main game loop
    while (true) {
      update();
      
      // Simple delay to control game speed
      try {
        Thread.sleep(16); // Approximately 60 FPS
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        break;
      }
    }
  }
  
  /**
   * Updates the game state, including paddle movement, ball movement,
   * collision detection, and brick destruction.
   */
  public void update() {
    // Move the paddle
    paddle.move();
    
    // Move the ball
    ball.move();
    
    // Check for collisions with walls
    if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getWidth()) {
      ball.bounceX();
    }
    
    if (ball.getY() <= 0) {
      ball.bounceY();
    }
    
    // Check for collision with paddle
    if (ball.intersects(paddle)) {
      ball.bounceY();
      // Adjust ball direction based on where it hits the paddle
      int paddleCenter = paddle.getX() + paddle.getWidth() / 2;
      int ballCenter = ball.getX() + ball.getWidth() / 2;
      int diff = ballCenter - paddleCenter;
      ball.setDx(diff / 5); // Adjust horizontal speed based on hit position
    }
    
    // Check for collision with bricks
    for (int i = 0; i < bricks.length; i++) {
      if (bricks[i] != null && ball.intersects(bricks[i])) {
        ball.bounceY();
        bricks[i].destroy();
        bricks[i] = null; // Remove destroyed brick
        break; // Only process one collision at a time
      }
    }
    
    // Check if ball went below paddle (game over condition)
    if (ball.getY() > WINDOW_HEIGHT) {
      System.out.println("Game Over!");
      System.exit(0);
    }
    
    // Check if all bricks are destroyed (win condition)
    boolean allDestroyed = true;
    for (Brick brick : bricks) {
      if (brick != null) {
        allDestroyed = false;
        break;
      }
    }
    
    if (allDestroyed) {
      System.out.println("You Win!");
      System.exit(0);
    }
  }
}