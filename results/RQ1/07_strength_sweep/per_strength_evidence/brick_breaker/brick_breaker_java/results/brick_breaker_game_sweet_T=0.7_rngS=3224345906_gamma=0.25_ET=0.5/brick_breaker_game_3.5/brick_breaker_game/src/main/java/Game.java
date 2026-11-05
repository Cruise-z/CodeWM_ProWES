/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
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
    
    /** Top margin for brick placement. */
    private static final int BRICK_TOP_MARGIN = 50;
    
    /** Left margin for brick placement. */
    private static final int BRICK_LEFT_MARGIN = 50;
    
    /**
     * Constructor for the Game class.
     * Initializes the game objects including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /**
     * Initializes the bricks array with brick objects.
     * Positions each brick appropriately on the screen.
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
     * Starts the game by initializing the game state and entering the game loop.
     * This method would typically be called once at the beginning of the game.
     */
    public void start() {
        // In a full implementation, this would start the game loop
        // For now, we just initialize the game state
        update();
    }
    
    /**
     * Updates the game state for one frame.
     * This includes updating the positions of the paddle, ball, and checking for collisions.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for ball collision with walls
        ball.bounce();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     * Destroys bricks that have been hit by the ball.
     */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (brick != null && ball.intersects(brick)) {
                brick.destroy();
                ball.bounce();
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     * Makes the ball bounce off the paddle if a collision occurs.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounce();
        }
    }
}