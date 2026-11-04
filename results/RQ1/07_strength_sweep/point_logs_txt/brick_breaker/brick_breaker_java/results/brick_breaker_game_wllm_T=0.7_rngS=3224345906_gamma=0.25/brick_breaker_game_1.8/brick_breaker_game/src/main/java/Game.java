/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object in the game */
    private Paddle paddle;
    
    /** The ball object in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Default constructor initializes game objects */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /** Initializes the bricks in a grid pattern */
    private void initializeBricks() {
        int brickWidth = 50;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        int horizontalSpacing = 10;
        int verticalSpacing = 10;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = startX + col * (brickWidth + horizontalSpacing);
                int y = startY + row * (brickHeight + verticalSpacing);
                bricks[row * BRICK_COLS + col] = new Brick(x, y, brickWidth, brickHeight);
            }
        }
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just initialize the game state
        update();
    }
    
    /**
     * Updates the game state by moving the paddle, ball, and checking collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        ball.bounce();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
    }
    
    /** Checks for collisions between the ball and bricks */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (brick != null && brick.isDestroyed()) {
                continue;
            }
            
            if (ball.intersects(brick)) {
                brick.destroy();
                ball.bounce();
                break; // Only process one collision per frame
            }
        }
    }
    
    /** Checks for collision between the ball and the paddle */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounce();
        }
    }
}