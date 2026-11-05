/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, updates game objects, and handles game flow.
 */
public class Game {
    /** The paddle object in the game */
    private Paddle paddle;
    
    /** The ball object in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of bricks per row */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Horizontal spacing between bricks */
    private static final int BRICK_SPACING_X = 5;
    
    /** Vertical spacing between bricks */
    private static final int BRICK_SPACING_Y = 5;
    
    /** Initial Y position for the first row of bricks */
    private static final int BRICK_START_Y = 50;

    /**
     * Constructor for the Game class.
     * Initializes game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 30);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize the bricks array
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        
        // Create bricks
        int brickX = BRICK_SPACING_X;
        int brickY = BRICK_START_Y;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICKS_PER_ROW; j++) {
                bricks[i * BRICKS_PER_ROW + j] = new Brick(
                    brickX, 
                    brickY, 
                    BRICK_WIDTH, 
                    BRICK_HEIGHT
                );
                brickX += BRICK_WIDTH + BRICK_SPACING_X;
            }
            brickX = BRICK_SPACING_X;
            brickY += BRICK_HEIGHT + BRICK_SPACING_Y;
        }
    }

    /**
     * Starts the game by initializing and running the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just update once
        update();
    }

    /**
     * Updates the game state.
     * This method handles movement, collision detection, and game logic.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball collisions with walls
        handleWallCollisions();
        
        // Handle ball collisions with bricks
        handleBrickCollisions();
        
        // Handle ball collisions with paddle
        handlePaddleCollision();
        
        // Check if ball is out of bounds
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position or end game
            ball.reset();
        }
    }
    
    /**
     * Handles collisions between the ball and walls.
     */
    private void handleWallCollisions() {
        // Left and right wall collisions
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].isDestroyed()) {
                continue;
            }
            
            if (ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                break; // Only one collision at a time
            }
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            // Ensure the hit position is within valid range [0, 1]
            hitPosition = Math.max(0, Math.min(1, hitPosition));
            
            // Adjust bounce angle
            if (hitPosition < 0.25) {
                ball.setAngle(-30); // Bounce to the left
            } else if (hitPosition < 0.5) {
                ball.setAngle(-15); // Bounce slightly to the left
            } else if (hitPosition < 0.75) {
                ball.setAngle(15);  // Bounce slightly to the right
            } else {
                ball.setAngle(30);  // Bounce to the right
            }
            
            ball.bounceY();
        }
    }
}