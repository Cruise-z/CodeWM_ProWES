/**
 * Game class manages the core game logic, state transitions, and result computation.
 * It coordinates between the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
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
    
    /** Initial y position of the first row of bricks. */
    private static final int BRICK_Y_START = 50;
    
    /**
     * Constructor for the Game class.
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        initializeBricks();
    }
    
    /**
     * Initializes the array of bricks at their starting positions.
     */
    private void initializeBricks() {
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int index = 0;
        for (int row = 0; row < BRICK_ROWS; row++) {
            int y = BRICK_Y_START + row * (BRICK_HEIGHT + BRICK_SPACING);
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = col * (BRICK_WIDTH + BRICK_SPACING) + BRICK_SPACING;
                this.bricks[index++] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop,
     * but for this implementation, we're focusing on the core logic.
     */
    public void start() {
        // In a full implementation, this would start the game loop
        // For now, we just initialize everything
        update();
    }
    
    /**
     * Updates the game state.
     * This includes moving the paddle, ball, checking collisions,
     * and updating the brick status.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions
        checkCollisions();
        
        // Check if all bricks are destroyed
        checkWinCondition();
    }
    
    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Adjust ball's horizontal speed based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setDirection(hitPosition - 0.5); // Adjust direction based on hit position
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark brick as destroyed
                ball.bounceY();
                break; // Only process one collision per frame
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
     * This is a simple win condition check.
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
            System.out.println("Congratulations! You've won!");
        }
    }
}