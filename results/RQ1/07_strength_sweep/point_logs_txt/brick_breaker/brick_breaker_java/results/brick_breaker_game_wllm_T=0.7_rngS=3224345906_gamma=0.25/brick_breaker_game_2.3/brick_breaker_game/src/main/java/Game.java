/**
 * Game class that manages the game state and logic.
 * This class coordinates the game elements including paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = (GAME_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /**
     * Constructor for the Game class.
     * Initializes the game elements.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        initializeBricks();
    }
    
    /**
     * Initializes the array of bricks at the top of the game area.
     */
    private void initializeBricks() {
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickY = 50;
        int brickX = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickY += BRICK_HEIGHT + BRICK_SPACING;
            brickX = BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain a loop that updates the game state
     * and renders the game graphics.
     */
    public void start() {
        // In a full implementation, this would contain the game loop
        // For now, we just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of the paddle, ball, and checks for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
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
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= GAME_HEIGHT - ball.getSize()) {
            // Reset ball position for demonstration purposes
            ball.resetPosition();
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                bricks[i] = null; // Mark brick as destroyed
                break; // Only process one collision per frame
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
            
            // Adjust ball direction based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            if (hitPosition < 0.25) {
                ball.setDirection(-1, -1); // Left side
            } else if (hitPosition < 0.5) {
                ball.setDirection(0, -1); // Center left
            } else if (hitPosition < 0.75) {
                ball.setDirection(0, -1); // Center right
            } else {
                ball.setDirection(1, -1); // Right side
            }
        }
    }
}