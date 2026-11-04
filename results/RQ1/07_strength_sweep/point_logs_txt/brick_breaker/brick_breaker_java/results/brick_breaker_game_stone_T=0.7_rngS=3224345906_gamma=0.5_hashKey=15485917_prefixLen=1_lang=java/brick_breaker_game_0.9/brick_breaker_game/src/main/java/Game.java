/**
 * Game class that manages the game state and logic.
 * This class contains the core domain logic for the Brick Breaker game.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = (WINDOW_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;

    /**
     * Constructor for the Game class.
     * Initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }

    /**
     * Initializes the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    /**
     * Starts the game loop.
     * This method would typically contain the main game loop,
     * but for simplicity we're just calling update once here.
     */
    public void start() {
        update();
    }

    /**
     * Updates the game state.
     * This method handles the game logic including paddle movement,
     * ball movement, collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball collisions with walls
        handleWallCollisions();
        
        // Handle ball collisions with bricks
        handleBrickCollisions();
        
        // Handle ball collisions with paddle
        handlePaddleCollision();
    }

    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
        // Left wall
        if (ball.getX() <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(0);
        }
        
        // Right wall
        if (ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.setDX(-ball.getDX());
            ball.setX(WINDOW_WIDTH - ball.getSize());
        }
        
        // Top wall
        if (ball.getY() <= 0) {
            ball.setDY(-ball.getDY());
            ball.setY(0);
        }
        
        // Bottom wall - game over condition
        if (ball.getY() >= WINDOW_HEIGHT) {
            // Reset ball position
            ball.setX(WINDOW_WIDTH / 2);
            ball.setY(WINDOW_HEIGHT / 2);
            ball.setDX(2); // Reset speed
            ball.setDY(2);
        }
    }

    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball direction
                ball.setDY(-ball.getDY());
                
                // Break out of loop to avoid multiple collisions in one frame
                break;
            }
        }
    }

    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() + ball.getSize()/2.0 - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -pi/2 and pi/2
            
            // Set new direction based on hit position
            ball.setDX(3 * Math.sin(angle));
            ball.setDY(-3 * Math.cos(angle));
            
            // Make sure ball moves upward after hitting paddle
            if (ball.getDY() > 0) {
                ball.setDY(-ball.getDY());
            }
            
            // Position the ball above the paddle to prevent sticking
            ball.setY(paddle.getY() - ball.getSize());
        }
    }
}