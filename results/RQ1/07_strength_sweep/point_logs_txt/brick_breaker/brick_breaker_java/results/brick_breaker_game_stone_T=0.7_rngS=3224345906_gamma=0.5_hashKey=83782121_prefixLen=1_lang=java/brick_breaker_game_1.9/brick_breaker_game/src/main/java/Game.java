/**
 * Game class that manages the game state and logic.
 * This class coordinates the paddle, ball, and bricks during gameplay.
 */
public class Game {
    /** The paddle object controlled by the player. */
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
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = (GAME_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickY = 50;
        for (int row = 0; row < BRICK_ROWS; row++) {
            int brickX = BRICK_SPACING;
            for (int col = 0; col < BRICK_COLS; col++) {
                this.bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game loop.
     * In a real implementation, this would contain the main game loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we just initialize everything
        update();
    }
    
    /**
     * Updates the game state.
     * This method would typically be called every frame.
     */
    public void update() {
        // Update paddle position (in a real game, this would be handled by input)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle collisions
        handleCollisions();
        
        // Check win condition
        checkWinCondition();
    }
    
    /**
     * Handles collisions between the ball and other game objects.
     */
    private void handleCollisions() {
        // Ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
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
            ball.setDirection(hitPosition - 0.5); // Adjust direction based on hit position
        }
        
        // Ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                ball.bounceY();
                bricks[i].destroy();
                bricks[i] = null; // Mark brick as destroyed
                break; // Only process one collision per frame
            }
        }
    }
    
    /**
     * Checks if the player has won the game.
     * The game is won when all bricks are destroyed.
     */
    private void checkWinCondition() {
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