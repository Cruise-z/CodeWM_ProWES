/**
 * Game class represents the main game logic for the Brick Breaker game.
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
    
    /** Gap between bricks. */
    private static final int BRICK_GAP = 5;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = (WINDOW_WIDTH - (BRICK_COLS + 1) * BRICK_GAP) / BRICK_COLS;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_GAP;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_GAP);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_GAP);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * In a real implementation, this would contain a game loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we just print a message to indicate the game has started
        System.out.println("Brick Breaker game started!");
    }
    
    /**
     * Updates the game state.
     * This method would typically be called every frame to update positions,
     * handle collisions, and check game conditions.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball collisions
        handleCollisions();
        
        // Check if game is over
        checkGameOver();
    }
    
    /**
     * Handles collisions between the ball and other game objects.
     */
    private void handleCollisions() {
        // Ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Adjust ball angle based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setDirection(hitPosition - 0.5); // -0.5 to 0.5 range
        }
        
        // Ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break; // Only one brick can be hit per update cycle
            }
        }
        
        // Ball falls below the screen
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position
            ball.reset(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        }
    }
    
    /**
     * Checks if the game is over (either win or lose conditions).
     */
    private void checkGameOver() {
        // Check if all bricks are destroyed
        boolean allDestroyed = true;
        for (Brick brick : bricks) {
            if (brick != null) {
                allDestroyed = false;
                break;
            }
        }
        
        if (allDestroyed) {
            System.out.println("Congratulations! You won!");
        }
    }
}