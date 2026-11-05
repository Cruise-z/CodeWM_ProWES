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
        
        // Initialize bricks
        initializeBricks();
    }

    /**
     * Initializes the bricks in the game.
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
     * Starts the game by initializing and beginning the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just initialize the game state
        update();
    }

    /**
     * Updates the game state including paddle, ball, and brick positions.
     */
    public void update() {
        // Update paddle position (assuming it's controlled externally or by input)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for collisions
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