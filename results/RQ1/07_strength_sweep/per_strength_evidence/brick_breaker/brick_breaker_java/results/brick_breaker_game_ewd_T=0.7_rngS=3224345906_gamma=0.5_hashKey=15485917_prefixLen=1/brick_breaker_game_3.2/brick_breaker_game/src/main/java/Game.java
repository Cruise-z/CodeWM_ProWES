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
    private static final int BRICK_WIDTH = 60;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Horizontal spacing between bricks. */
    private static final int BRICK_SPACING_X = 5;
    
    /** Vertical spacing between bricks. */
    private static final int BRICK_SPACING_Y = 5;
    
    /** Initial horizontal speed of the ball. */
    private static final double BALL_SPEED_X = 3.0;
    
    /** Initial vertical speed of the ball. */
    private static final double BALL_SPEED_Y = -3.0;

    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle(300, 550, 100, 10);
        this.ball = new Ball(300, 300, 10, BALL_SPEED_X, BALL_SPEED_Y);
        
        // Initialize bricks array
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }

    /**
     * Initializes the bricks in a grid pattern at the top of the game area.
     */
    private void initializeBricks() {
        int startX = 50;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING_X);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING_Y);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    /**
     * Starts the game loop by initializing game components and beginning updates.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just perform one update cycle
        update();
    }

    /**
     * Updates the game state including paddle position, ball movement, and collision detection.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions
        checkCollisions();
    }

    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 600) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Adjust ball direction based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setDirection(hitPosition - 0.5); // -0.5 to 0.5 range
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark brick as destroyed
                ball.bounceY();
                break; // Only process one collision per frame
            }
        }
        
        // Check if ball falls below the screen
        if (ball.getY() > 600) {
            // Reset ball position for demo purposes
            ball.reset(300, 300);
        }
    }
}