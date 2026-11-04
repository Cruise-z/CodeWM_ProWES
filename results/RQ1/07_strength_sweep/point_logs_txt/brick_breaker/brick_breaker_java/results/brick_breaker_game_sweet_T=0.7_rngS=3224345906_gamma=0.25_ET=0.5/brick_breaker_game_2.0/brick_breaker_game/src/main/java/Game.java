/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, updates game objects, and handles game flow.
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
    
    /** Initialize the bricks in a grid pattern */
    private void initializeBricks() {
        int brickWidth = 50;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        int spacingX = 10;
        int spacingY = 10;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = startX + col * (brickWidth + spacingX);
                int y = startY + row * (brickHeight + spacingY);
                bricks[row * BRICK_COLS + col] = new Brick(x, y, brickWidth, brickHeight);
            }
        }
    }
    
    /**
     * Start the game by initializing and running the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Update the game state including paddle, ball, and brick positions.
     * This method would typically be called in a game loop.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing off walls
        handleWallCollisions();
        
        // Handle ball collisions with bricks
        handleBrickCollisions();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
    }
    
    /** Handle collisions between the ball and walls */
    private void handleWallCollisions() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= 800 - ball.getWidth()) {
            ball.bounce("horizontal");
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounce("vertical");
        }
        
        // Ball falls below paddle (game over condition)
        if (ball.getY() > 600) {
            // Reset ball position for demo purposes
            ball.resetPosition();
        }
    }
    
    /** Handle collisions between the ball and bricks */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].isDestroyed()) {
                // Remove destroyed brick from array
                bricks[i] = null;
            }
        }
    }
    
    /** Handle collision between the ball and the paddle */
    private void handlePaddleCollision() {
        // Simple collision detection with paddle
        if (ball.intersects(paddle)) {
            ball.bounce("vertical");
        }
    }
}