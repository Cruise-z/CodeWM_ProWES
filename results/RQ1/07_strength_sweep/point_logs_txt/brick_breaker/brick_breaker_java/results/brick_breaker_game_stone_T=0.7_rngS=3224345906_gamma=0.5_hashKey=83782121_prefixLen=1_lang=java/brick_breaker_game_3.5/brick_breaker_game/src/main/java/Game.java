/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, updates game objects, and handles game flow.
 */
public class Game {
    /** The paddle object controlled by the player. */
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
     * Initializes the game objects including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Sets up the position and status of each brick.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[row * BRICK_COLS + col] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically be called once at the beginning of the game.
     */
    public void start() {
        // Game loop would go here in a full implementation
        // For now, we just initialize everything
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of all game objects and handles collisions.
     */
    public void update() {
        // Update paddle position (assumes input handling elsewhere)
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
        // Left wall collision
        if (ball.getX() <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(0); // Prevent ball from going outside the window
        }
        
        // Right wall collision
        if (ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.setDX(-ball.getDX());
            ball.setX(WINDOW_WIDTH - ball.getSize()); // Prevent ball from going outside the window
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.setDY(-ball.getDY());
            ball.setY(0); // Prevent ball from going outside the window
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        // Simple collision detection with paddle
        if (ball.getY() + ball.getSize() >= paddle.getY() && 
            ball.getY() <= paddle.getY() + paddle.getHeight() &&
            ball.getX() + ball.getSize() >= paddle.getX() && 
            ball.getX() <= paddle.getX() + paddle.getWidth()) {
            
            // Reverse the ball's vertical direction when hitting the paddle
            ball.setDY(-Math.abs(ball.getDY()));
            
            // Adjust ball's horizontal position to prevent sticking
            if (ball.getX() < paddle.getX()) {
                ball.setX(paddle.getX() - ball.getSize());
            } else if (ball.getX() > paddle.getX() + paddle.getWidth() - ball.getSize()) {
                ball.setX(paddle.getX() + paddle.getWidth());
            }
        }
    }
    
    /**
     * Handles collisions between the ball and the bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].isDestroyed()) {
                continue;
            }
            
            // Simple rectangle collision detection
            if (ball.getX() + ball.getSize() >= bricks[i].getX() &&
                ball.getX() <= bricks[i].getX() + bricks[i].getWidth() &&
                ball.getY() + ball.getSize() >= bricks[i].getY() &&
                ball.getY() <= bricks[i].getY() + bricks[i].getHeight()) {
                
                // Mark brick as destroyed
                bricks[i].destroy();
                
                // Reverse the ball's vertical direction
                ball.setDY(-ball.getDY());
                
                // If the ball hits from the side, reverse horizontal direction too
                if (ball.getY() < bricks[i].getY() || ball.getY() > bricks[i].getY() + bricks[i].getHeight()) {
                    ball.setDY(-ball.getDY());
                } else {
                    ball.setDX(-ball.getDX());
                }
                
                break; // Only one collision per update
            }
        }
    }
}