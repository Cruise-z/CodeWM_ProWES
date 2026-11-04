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
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 60;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Horizontal spacing between bricks */
    private static final int BRICK_SPACING_X = 5;
    
    /** Vertical spacing between bricks */
    private static final int BRICK_SPACING_Y = 5;
    
    /** Top margin for bricks */
    private static final int BRICK_TOP_MARGIN = 50;
    
    /** Left margin for bricks */
    private static final int BRICK_LEFT_MARGIN = 30;

    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }

    /**
     * Initializes the bricks array with brick objects.
     */
    private void initializeBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = BRICK_LEFT_MARGIN + col * (BRICK_WIDTH + BRICK_SPACING_X);
                int y = BRICK_TOP_MARGIN + row * (BRICK_HEIGHT + BRICK_SPACING_Y);
                bricks[row * BRICK_COLS + col] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    /**
     * Starts the game by initializing game objects and beginning the game loop.
     */
    public void start() {
        // Initialize game objects
        paddle.setPosition(300, 550);
        ball.setPosition(400, 300);
        ball.setVelocity(2, -2);
        
        // Start the game loop or main update cycle
        update();
    }

    /**
     * Updates the game state including paddle position, ball position,
     * collision detection, and brick destruction.
     */
    public void update() {
        // Update paddle position (this would typically be driven by user input)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for collisions with walls
        ball.bounce();
        
        // Check for collisions with bricks
        checkBrickCollisions();
        
        // Check for collisions with paddle
        checkPaddleCollision();
        
        // Check if ball is out of bounds
        if (ball.getY() > 600) {
            // Reset ball position for demonstration
            ball.setPosition(400, 300);
            ball.setVelocity(2, -2);
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].isDestroyed()) {
                continue;
            }
            
            if (ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounce();
                break;
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounce();
        }
    }
}