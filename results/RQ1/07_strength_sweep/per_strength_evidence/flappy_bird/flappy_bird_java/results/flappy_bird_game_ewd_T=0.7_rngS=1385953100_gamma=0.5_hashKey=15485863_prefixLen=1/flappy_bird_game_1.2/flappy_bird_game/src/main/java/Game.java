/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and managing interactions between game entities.
 */
public class Game {
    /** The bird object in the game */
    private Bird bird;
    
    /** The pipe object in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and entering the game loop.
     * This method sets up the initial conditions and begins the main game loop.
     */
    public void startGame() {
        // Initialize game state
        isRunning = true;
        
        // Generate initial pipe
        pipe.generate();
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen, generate new pipe
            if (pipe.getXPosition() < -52) {
                pipe.generate();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Check if bird passed the pipe
            if (!pipe.isPassed() && pipe.getXPosition() + 52 < bird.getXPosition()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
            
            // Simple delay to control game speed (in a real implementation, this would be more sophisticated)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}