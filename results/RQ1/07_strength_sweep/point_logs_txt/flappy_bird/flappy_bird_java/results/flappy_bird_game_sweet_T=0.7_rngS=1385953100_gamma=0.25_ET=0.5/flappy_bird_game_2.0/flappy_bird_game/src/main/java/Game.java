/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe obstacles in the game */
    private Pipe pipe;
    /** Detector for collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    /** Manages the game score */
    private ScoreBoard scoreBoard;
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game instance with default entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(600); // Assuming a window height of 600
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate(600); // Reset pipe with new random heights
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false; // End the game on collision
                break;
            }
            
            // Update score when bird passes through pipe
            // Simple check: if bird's x position is greater than pipe's x position,
            // we assume the bird has passed through
            if (bird.getXPosition() > pipe.getXPosition() + 50) {
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed (simulating frame rate)
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}