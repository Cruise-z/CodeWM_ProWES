/**
 * Game class that manages the overall game state and logic.
 * This class coordinates between the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Flag to indicate if the game is running. */
    private boolean isRunning;
    
    /** Default constructor for the Game class. */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[10]; // Create 10 bricks
        initializeBricks();
        this.isRunning = false;
    }
    
    /**
     * Initializes the bricks array with Brick objects.
     */
    private void initializeBricks() {
        for (int i = 0; i < bricks.length; i++) {
            bricks[i] = new Brick();
        }
    }
    
    /**
     * Starts the game by initializing game state and beginning the main loop.
     */
    public void start() {
        isRunning = true;
        // In a real implementation, this would start a game loop
        // For now, we'll just set the running flag and update once
        update();
    }
    
    /**
     * Updates the game state by calling update methods on all game objects.
     */
    public void update() {
        if (!isRunning) {
            return;
        }
        
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for ball bouncing
        ball.bounce();
        
        // Check for brick destruction
        for (Brick brick : bricks) {
            if (brick != null) {
                brick.destroy();
            }
        }
    }
}