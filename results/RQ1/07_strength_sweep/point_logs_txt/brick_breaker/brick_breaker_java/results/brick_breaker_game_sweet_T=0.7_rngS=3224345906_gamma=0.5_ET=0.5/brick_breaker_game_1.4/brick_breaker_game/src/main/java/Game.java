/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, updates game objects, and handles game events.
 */
public class Game {
    /** The paddle object in the game */
    private Paddle paddle;
    
    /** The ball object in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Width of the game area */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of bricks per row */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /** Initialize the bricks in the game */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                bricks[index] = new Brick(
                    startX + col * (BRICK_WIDTH + BRICK_SPACING),
                    startY + row * (BRICK_HEIGHT + BRICK_SPACING),
                    BRICK_WIDTH,
                    BRICK_HEIGHT
                );
            }
        }
    }
    
    /** Start the game loop */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /** Update the game state */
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
    
    /** Handle collisions with walls */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() <= 0) {
            ball.setVelocityX(-ball.getVelocityX());
            ball.setX(0);
        }
        
        // Right wall collision
        if (ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.setVelocityX(-ball.getVelocityX());
            ball.setX(GAME_WIDTH - ball.getSize());
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.setVelocityY(-ball.getVelocityY());
            ball.setY(0);
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() >= GAME_HEIGHT) {
            // Reset ball position for demo purposes
            ball.resetPosition();
        }
    }
    
    /** Handle collisions with bricks */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.collidesWith(bricks[i])) {
                // Remove the brick
                bricks[i] = null;
                
                // Change ball direction
                ball.setVelocityY(-ball.getVelocityY());
                
                // Break out of loop since only one collision at a time
                break;
            }
        }
    }
    
    /** Handle collision with paddle */
    private void handlePaddleCollision() {
        if (ball.collidesWith(paddle)) {
            // Change ball direction based on where it hits the paddle
            double hitPosition = (ball.getX() + ball.getSize() / 2.0 - paddle.getX()) / paddle.getWidth();
            
            // Adjust angle based on hit position
            double angle = (hitPosition - 0.5) * Math.PI / 2; // -45 to 45 degrees
            
            // Set new velocity
            ball.setVelocityX(Math.sin(angle) * ball.getSpeed());
            ball.setVelocityY(-Math.abs(Math.cos(angle) * ball.getSpeed()));
            
            // Make sure ball moves upward after hitting paddle
            if (ball.getVelocityY() > 0) {
                ball.setVelocityY(-ball.getVelocityY());
            }
            
            // Move ball above paddle to prevent sticking
            ball.setY(paddle.getY() - ball.getSize());
        }
    }
}