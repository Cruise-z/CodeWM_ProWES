/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class handles the coordination between the bird, pipes, collision detection,
 * and score management.
 */
public class Game {
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The pipe object representing obstacles */
    private Pipe pipe;
    
    /** Collision detector for checking collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking and updating the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game instance with default game entities.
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
        
        // Generate initial pipe
        pipe.generate();
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen
            if (pipe.isOffScreen()) {
                // Generate a new pipe
                pipe.generate();
                
                // Update score when bird passes pipe
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Game over logic would go here
                isRunning = false;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50); // Sleep for 50 milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}