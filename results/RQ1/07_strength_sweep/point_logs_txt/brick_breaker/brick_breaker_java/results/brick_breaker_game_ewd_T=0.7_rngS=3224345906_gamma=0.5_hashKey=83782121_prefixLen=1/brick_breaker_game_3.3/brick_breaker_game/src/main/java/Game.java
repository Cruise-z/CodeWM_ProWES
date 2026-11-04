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
    
    /** Initial x position of the paddle */
    private static final int PADDLE_X = (WINDOW_WIDTH - 100) / 2;
    
    /** Initial y position of the paddle */
    private static final int PADDLE_Y = WINDOW_HEIGHT - 50;
    
    /** Initial x position of the ball */
    private static final int BALL_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball */
    private static final int BALL_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball */
    private static final int BALL_DX = 3;
    
    /** Initial y velocity of the ball */
    private static final int BALL_DY = -3;
    
    /**
     * Constructor for the Game class.
     * Initializes game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        paddle = new Paddle(PADDLE_X, PADDLE_Y);
        
        // Initialize the ball
        ball = new Ball(BALL_X, BALL_Y, BALL_DX, BALL_DY);
        
        // Initialize bricks array
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Create bricks
        createBricks();
    }
    
    /**
     * Creates and positions the bricks in the game.
     */
    private void createBricks() {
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
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a full implementation, this would start the game loop
        // For now, we just print a message indicating the game has started
        System.out.println("Brick Breaker game started!");
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of all game objects and handles collisions.
     */
    public void update() {
        // Update paddle position (in a real game, this would be based on input)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball bouncing off walls
        handleWallCollisions();
        
        // Handle ball bouncing off paddle
        handlePaddleCollision();
        
        // Handle ball hitting bricks
        handleBrickCollisions();
    }
    
    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getWidth()) {
            ball.bounceX();
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Ball falls below the screen (game over condition)
        if (ball.getY() > WINDOW_HEIGHT) {
            System.out.println("Game Over!");
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
            
            // Adjust ball direction based on where it hits the paddle
            int paddleCenter = paddle.getX() + paddle.getWidth() / 2;
            int ballCenter = ball.getX() + ball.getWidth() / 2;
            int diff = ballCenter - paddleCenter;
            
            // Modify ball's horizontal speed based on hit position
            ball.setDx(diff / 10); // Adjust sensitivity as needed
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark brick as destroyed
                ball.bounceY();
                
                // Check if all bricks are destroyed
                if (areAllBricksDestroyed()) {
                    System.out.println("Level Complete!");
                }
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