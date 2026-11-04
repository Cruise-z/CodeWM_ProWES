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
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of bricks per row */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Gap between bricks */
    private static final int BRICK_GAP = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_GAP;
        int brickY = 50;
        
        for (int i = 0; i < bricks.length; i++) {
            // Calculate position for each brick
            if (i > 0 && i % BRICKS_PER_ROW == 0) {
                brickY += BRICK_HEIGHT + BRICK_GAP;
                brickX = BRICK_GAP;
            }
            
            bricks[i] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            brickX += BRICK_WIDTH + BRICK_GAP;
        }
    }
    
    /**
     * Starts the game by initializing the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method should be called regularly to update positions and handle collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball collision with walls
        handleWallCollisions();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
        
        // Handle ball collision with bricks
        handleBrickCollisions();
    }
    
    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() - BALL_RADIUS <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(BALL_RADIUS); // Prevent sticking to wall
        }
        
        // Right wall collision
        if (ball.getX() + BALL_RADIUS >= WINDOW_WIDTH) {
            ball.setDX(-ball.getDX());
            ball.setX(WINDOW_WIDTH - BALL_RADIUS); // Prevent sticking to wall
        }
        
        // Top wall collision
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.setDY(-ball.getDY());
            ball.setY(BALL_RADIUS); // Prevent sticking to wall
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() + BALL_RADIUS >= WINDOW_HEIGHT) {
            // Reset ball position
            ball.setX(WINDOW_WIDTH / 2);
            ball.setY(WINDOW_HEIGHT / 2);
            ball.setDX(INITIAL_BALL_SPEED);
            ball.setDY(INITIAL_BALL_SPEED);
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        // Check if ball intersects with paddle
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where ball hits paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Set new direction based on angle
            ball.setDX(Math.sin(angle) * INITIAL_BALL_SPEED);
            ball.setDY(-Math.abs(Math.cos(angle) * INITIAL_BALL_SPEED));
            
            // Ensure ball moves upwards after hitting paddle
            if (ball.getDY() > 0) {
                ball.setDY(-ball.getDY());
            }
            
            // Move ball above paddle to prevent immediate re-collision
            ball.setY(paddle.getY() - BALL_RADIUS);
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        // Iterate through all bricks
        for (int i = 0; i < bricks.length; i++) {
            // Skip destroyed bricks
            if (bricks[i].isDestroyed()) {
                continue;
            }
            
            // Check if ball intersects with brick
            if (ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                
                // Reverse ball's vertical direction
                ball.setDY(-ball.getDY());
                
                // Optional: Add score increment here
                break; // Only process one collision per frame
            }
        }
    }
}