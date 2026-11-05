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
    
    /** Number of bricks per row. */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final int INITIAL_BALL_SPEED = 3;
    
    /**
     * Constructor for the Game class.
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        
        // Initialize bricks in a grid pattern
        int startX = (GAME_WIDTH - (BRICKS_PER_ROW * (BRICK_WIDTH + BRICK_SPACING) - BRICK_SPACING)) / 2;
        int startY = 50;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int brickIndex = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game by initializing the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the core game logic including:
     * - Moving the paddle
     * - Moving the ball
     * - Checking for collisions
     * - Updating brick states
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions
        checkBallCollisions();
        
        // Check if all bricks are destroyed
        checkWinCondition();
    }
    
    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkBallCollisions() {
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
            // Adjust ball angle based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setAngle(hitPosition - 0.5); // -0.5 to 0.5 range
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                bricks[i] = null; // Remove the brick from the array
                break; // Only process one collision per frame
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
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
            System.out.println("Congratulations! You've cleared all the bricks!");
        }
    }
}