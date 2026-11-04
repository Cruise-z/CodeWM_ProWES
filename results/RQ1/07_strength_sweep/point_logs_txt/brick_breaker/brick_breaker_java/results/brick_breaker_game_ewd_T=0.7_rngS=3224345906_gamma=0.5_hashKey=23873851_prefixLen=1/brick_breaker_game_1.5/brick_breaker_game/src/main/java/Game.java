/**
 * Game class that manages the game state and logic.
 * This class coordinates the paddle, ball, and bricks during gameplay.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /**
     * Constructor for the Game class.
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickIndex = row * BRICK_COLS + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                
                // Alternate brick colors for visual effect
                BrickColor color = BrickColor.values()[row % BrickColor.values().length];
                this.bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT, color);
            }
        }
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we'll just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This method would typically be called repeatedly in a game loop.
     */
    public void update() {
        // Update paddle position (in a real implementation, this would be based on input)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball collisions
        handleBallCollisions();
        
        // Check if all bricks are destroyed
        if (areAllBricksDestroyed()) {
            System.out.println("Congratulations! You won!");
        }
    }
    
    /**
     * Handles collisions between the ball and other game objects.
     */
    private void handleBallCollisions() {
        // Check collision with walls
        if (ball.getX() - BALL_RADIUS <= 0 || ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Add some angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setAngle(hitPosition - 0.5); // Adjust angle based on hit position
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break; // Only process one collision per frame
            }
        }
        
        // Check if ball falls below the screen
        if (ball.getY() > GAME_HEIGHT) {
            System.out.println("Game Over!");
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