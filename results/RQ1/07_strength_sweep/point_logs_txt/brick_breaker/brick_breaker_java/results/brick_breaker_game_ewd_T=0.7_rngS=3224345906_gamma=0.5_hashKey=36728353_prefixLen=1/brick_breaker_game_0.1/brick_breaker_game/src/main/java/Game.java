/**
 * Game class represents the main game logic for Brick Breaker.
 * This class manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle in the game */
    private Paddle paddle;
    
    /** The ball in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 60;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Horizontal spacing between bricks */
    private static final int BRICK_SPACING_X = 5;
    
    /** Vertical spacing between bricks */
    private static final int BRICK_SPACING_Y = 5;
    
    /** Initial y position for the first row of bricks */
    private static final int BRICK_START_Y = 50;
    
    /**
     * Constructor for Game class.
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Creates a grid of bricks at the top of the screen.
     */
    private void initializeBricks() {
        int brickStartX = 50;
        int brickStartY = BRICK_START_Y;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickIndex = row * BRICK_COLS + col;
                int x = brickStartX + col * (BRICK_WIDTH + BRICK_SPACING_X);
                int y = brickStartY + row * (BRICK_HEIGHT + BRICK_SPACING_Y);
                
                bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop,
     * but for this implementation, we'll just call update once.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just update the game state once
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the game logic including updating positions
     * and checking for collisions.
     */
    public void update() {
        // Update paddle position (in a real game, this would be based on input)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for ball collision with walls
        checkWallCollisions();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     * Reverses the ball's direction if it hits a wall.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= 800 - ball.getWidth()) {
            ball.bounce(true); // true for horizontal bounce
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounce(false); // false for vertical bounce
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= 600 - ball.getHeight()) {
            // In a real implementation, this would trigger a game over
            // For now, we'll just reverse the vertical direction
            ball.bounce(false);
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     * Removes destroyed bricks and reverses ball direction if needed.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].isDestroyed()) {
                // Skip already destroyed bricks
                continue;
            }
            
            if (ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                
                // Reverse ball direction
                ball.bounce(false); // Vertical bounce
                break; // Only handle one collision per frame
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     * Reverses the ball's vertical direction if it hits the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounce(false); // Vertical bounce
        }
    }
}