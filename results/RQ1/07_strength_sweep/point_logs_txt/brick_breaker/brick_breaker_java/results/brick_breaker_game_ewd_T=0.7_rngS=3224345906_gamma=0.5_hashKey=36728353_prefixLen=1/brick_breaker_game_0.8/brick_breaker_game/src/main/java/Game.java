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
     * Constructor for the Game class.
     * Initializes the paddle, ball, and bricks.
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
        int startX = 50;
        int startY = BRICK_START_Y;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING_X);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING_Y);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically be called once to begin gameplay.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just print a message
        System.out.println("Game started");
    }
    
    /**
     * Updates the game state.
     * This method should be called every frame or update cycle.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for collisions
        checkCollisions();
        
        // Check if all bricks are destroyed
        if (areAllBricksDestroyed()) {
            System.out.println("Congratulations! You won!");
        }
    }
    
    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 800 - ball.getSize()) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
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