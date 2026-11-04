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
  
  /** Spacing between bricks. */
  private static final int BRICK_SPACING = 5;
  
  /** Width of each brick. */
  private static final int BRICK_WIDTH = 75;
  
  /** Height of each brick. */
  private static final int BRICK_HEIGHT = 20;

  /**
   * Initializes the game components including paddle, ball, and bricks.
   */
  public Game() {
    this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 30);
    this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
    
    // Initialize bricks
    this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
    int brickX = BRICK_SPACING;
    int brickY = 50;
    
    for (int i = 0; i < BRICK_ROWS; i++) {
      for (int j = 0; j < BRICKS_PER_ROW; j++) {
        this.bricks[i * BRICKS_PER_ROW + j] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
        brickX += BRICK_WIDTH + BRICK_SPACING;
      }
      brickX = BRICK_SPACING;
      brickY += BRICK_HEIGHT + BRICK_SPACING;
    }
  }

  /**
   * Starts the game by initializing and running the game loop.
   */
  public void start() {
    // In a real implementation, this would start the game loop
    // For now, we just initialize the game state
    update();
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
    if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
      ball.bounceHorizontal();
    }
    
    if (ball.getY() <= 0) {
      ball.bounceVertical();
    }
    
    // Check for collision with paddle
    if (ball.intersects(paddle)) {
      ball.bounceVertical();
      // Add some angle based on where the ball hits the paddle
      double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
      ball.setAngle(hitPosition - 0.5); // Adjust angle based on hit position
    }
    
    // Check for collision with bricks
    for (int i = 0; i < bricks.length; i++) {
      if (bricks[i] != null && ball.intersects(bricks[i])) {
        bricks[i].destroy();
        bricks[i] = null;
        ball.bounceVertical();
        break; // Only process one collision at a time
      }
    }
    
    // Check if ball is out of bounds (bottom of screen)
    if (ball.getY() > WINDOW_HEIGHT) {
      // Reset ball position
      ball.reset(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
    }
  }
}