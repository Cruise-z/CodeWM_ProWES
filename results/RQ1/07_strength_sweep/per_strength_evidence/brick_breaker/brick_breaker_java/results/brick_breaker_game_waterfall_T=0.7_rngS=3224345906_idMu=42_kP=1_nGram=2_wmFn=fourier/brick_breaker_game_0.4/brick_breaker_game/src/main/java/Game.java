/**
 * Game class that manages the game state and logic.
 * This class coordinates the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;

    /** Number of bricks in the game. */
    private static final int BRICK_COUNT = 10;

    /**
     * Initializes the game components.
     * Sets up the paddle, ball, and bricks with default positions.
     */
    public Game() {
        // Initialize paddle at the bottom center
        this.paddle = new Paddle(350, 550);
        
        // Initialize ball at the center
        this.ball = new Ball(400, 300);
        
        // Initialize bricks in a grid pattern
        this.bricks = new Brick[BRICK_COUNT];
        for (int i = 0; i < BRICK_COUNT; i++) {
            // Position bricks in a row at the top of the screen
            this.bricks[i] = new Brick(50 + i * 70, 50);
        }
    }

    /**
     * Starts the game loop.
     * This method would typically start a game loop that updates
     * the game state and renders the graphics.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just initialize the game state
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
        
        // Check for ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.bounce("x");
        }
        if (ball.getY() <= 0) {
            ball.bounce("y");
        }
        
        // Check for ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce("y");
        }
        
        // Check for ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounce("y");
                // Remove the brick from the array after destroying it
                bricks[i] = null;
                break;
            }
        }
        
        // Check if all bricks are destroyed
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