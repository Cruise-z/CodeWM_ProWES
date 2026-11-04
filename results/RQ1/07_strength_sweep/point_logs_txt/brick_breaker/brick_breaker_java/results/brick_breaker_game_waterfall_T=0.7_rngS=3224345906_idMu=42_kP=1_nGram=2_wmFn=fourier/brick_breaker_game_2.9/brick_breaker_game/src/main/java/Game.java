/**
 * Game class that manages the game state and logic for the Brick Breaker game.
 * This class contains the main game loop and coordinates between paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that need to be destroyed. */
    private Brick[] bricks;
    
    /** Flag to indicate if the game is running. */
    private boolean isRunning;
    
    /** Default constructor for the Game class. */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[10]; // Initialize array with 10 bricks
        for (int i = 0; i < bricks.length; i++) {
            bricks[i] = new Brick();
        }
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the main loop.
     */
    public void start() {
        isRunning = true;
        System.out.println("Game started");
        
        // In a real implementation, this would contain the main game loop
        // For now, we'll just call update once to demonstrate the flow
        update();
    }
    
    /**
     * Updates the game state by calling update methods on all game objects.
     * This method represents the main game loop step.
     */
    public void update() {
        if (!isRunning) {
            return;
        }
        
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball bouncing
        ball.bounce();
        
        // Check if any bricks should be destroyed
        for (Brick brick : bricks) {
            if (brick != null) {
                brick.destroy();
            }
        }
        
        System.out.println("Game updated");
    }
}