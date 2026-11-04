/**
 * Game class manages the core game logic, state transitions, and result computation.
 * It coordinates between the paddle, ball, and bricks to control the game flow.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;

    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 50;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Horizontal spacing between bricks. */
    private static final int BRICK_SPACING_X = 5;
    
    /** Vertical spacing between bricks. */
    private static final int BRICK_SPACING_Y = 5;
    
    /** Initial x position of the first brick. */
    private static final int BRICK_START_X = 50;
    
    /** Initial y position of the first brick. */
    private static final int BRICK_START_Y = 50;

    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(200, 400, 100, 10);
        this.ball = new Ball(250, 300, 5, 5);
        
        // Initialize bricks array
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Create bricks in a grid pattern
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = BRICK_START_X + col * (BRICK_WIDTH + BRICK_SPACING_X);
                int brickY = BRICK_START_Y + row * (BRICK_HEIGHT + BRICK_SPACING_Y);
                this.bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    /**
     * Starts the game loop by initializing game components and beginning updates.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }

    /**
     * Updates the game state including paddle position, ball movement,
     * collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions and handle them
        checkCollisions();
        
        // Check if all bricks are destroyed
        if (areAllBricksDestroyed()) {
            System.out.println("Congratulations! You've cleared all bricks!");
        }
    }
    
    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 500 - ball.getSize()) {
            ball.bounceHorizontal();
        }
        if (ball.getY() <= 0) {
            ball.bounceVertical();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
            // Adjust ball's vertical speed based on where it hits the paddle
            int paddleCenter = paddle.getX() + paddle.getWidth() / 2;
            int ballCenter = ball.getX() + ball.getSize() / 2;
            int diff = ballCenter - paddleCenter;
            ball.setSpeedX(diff / 10); // Adjust horizontal speed based on hit position
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark brick as destroyed
                ball.bounceVertical();
                break; // Only process one collision per frame
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
     *
     * @return true if all bricks are destroyed, false otherwise
     */
    private boolean areAllBricksDestroyed() {
        for (Brick brick : bricks) {
            if (brick != null) {
                return false;
            }
        }
        return true;
    }
}