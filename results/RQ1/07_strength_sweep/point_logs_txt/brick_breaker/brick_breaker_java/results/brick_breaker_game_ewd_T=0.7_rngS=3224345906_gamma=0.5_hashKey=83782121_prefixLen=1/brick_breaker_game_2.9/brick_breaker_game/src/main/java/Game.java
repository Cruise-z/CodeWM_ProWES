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
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = (WINDOW_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /** Initial speed of the ball */
    private static final double BALL_SPEED = 3.0;

    /**
     * Constructor for the Game class.
     * Initializes the game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }

    /**
     * Initializes the bricks in the game.
     * Creates bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a full implementation, this would start the game loop
        // For now, we just call update once to demonstrate functionality
        update();
    }

    /**
     * Updates the game state.
     * This method updates the position of the paddle, ball,
     * checks for collisions, and destroys bricks when hit.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions with walls
        checkWallCollisions();
        
        // Check for collisions with paddle
        checkPaddleCollision();
        
        // Check for collisions with bricks
        checkBrickCollisions();
    }

    /**
     * Checks for collisions with the walls.
     * Reverses the ball's direction if it hits a wall.
     */
    private void checkWallCollisions() {
        // Left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.reverseX();
        }
        
        // Top wall
        if (ball.getY() <= 0) {
            ball.reverseY();
        }
        
        // Bottom wall - game over condition
        if (ball.getY() >= WINDOW_HEIGHT) {
            // Reset ball position or end game
            ball.resetPosition(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        }
    }

    /**
     * Checks for collision with the paddle.
     * Bounces the ball if it hits the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = (hitPosition - 0.5) * Math.PI / 2; // -45 to 45 degrees
            
            // Bounce the ball
            ball.bounce(angle);
        }
    }

    /**
     * Checks for collisions with bricks.
     * Destroys bricks that are hit by the ball.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Bounce the ball
                ball.reverseY();
                break; // Only one brick can be hit per frame
            }
        }
    }
}