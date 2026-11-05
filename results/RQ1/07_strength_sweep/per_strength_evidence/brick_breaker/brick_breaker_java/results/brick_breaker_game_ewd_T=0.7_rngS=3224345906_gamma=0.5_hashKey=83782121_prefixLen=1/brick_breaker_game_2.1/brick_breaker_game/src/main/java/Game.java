/**
 * Game class that manages the game state and logic.
 * This class contains the main game loop and coordinates all game elements.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Flag to indicate if the game is running. */
    private boolean isRunning;
    
    /** Number of bricks in the game. */
    private static final int BRICK_COUNT = 10;
    
    /** Default constructor initializes game objects. */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[BRICK_COUNT];
        for (int i = 0; i < BRICK_COUNT; i++) {
            this.bricks[i] = new Brick();
        }
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and entering the main loop.
     */
    public void start() {
        isRunning = true;
        System.out.println("Game started");
        
        // Main game loop
        while (isRunning) {
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including paddle, ball, and brick positions.
     * This method handles game logic such as collision detection and game state changes.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing
        ball.bounce();
        
        // Check if any brick should be destroyed
        for (Brick brick : bricks) {
            if (brick != null) {
                brick.destroy();
            }
        }
    }
}