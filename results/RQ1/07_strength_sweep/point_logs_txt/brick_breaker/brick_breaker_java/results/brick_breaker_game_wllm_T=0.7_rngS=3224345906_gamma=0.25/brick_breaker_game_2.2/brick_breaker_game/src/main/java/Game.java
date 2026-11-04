/**
 * Game class that manages the game state and logic.
 * This class coordinates the game elements including paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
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
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Initial position of the first brick. */
    private static final int BRICK_START_X = 50;
    private static final int BRICK_START_Y = 50;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /**
     * Constructor for the Game class.
     * Initializes the game elements.
     */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern.
     */
    private void initializeBricks() {
        int index = 0;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = BRICK_START_X + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = BRICK_START_Y + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[index++] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the game logic such as moving objects,
     * checking collisions, and updating the game state.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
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
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Add some angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setAngle(hitPosition * Math.PI / 2 - Math.PI / 4); // Adjust angle based on hit position
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                break; // Only handle one collision per frame
            }
        }
        
        // Check if ball falls below the screen
        if (ball.getY() > WINDOW_HEIGHT) {
            System.out.println("Game Over! Ball fell off the screen.");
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