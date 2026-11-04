/**
 * Game class orchestrates the main game loop and manages game objects.
 * It handles the coordination between bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird object in the game */
    private Bird bird;
    
    /** The pipe object in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Start the game and run the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate();
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen, if so generate a new one
            if (pipe.getXPosition() < -50) {
                pipe.generate();
            }
            
            // Update score if bird passes the pipe
            if (!pipe.isPassed() && pipe.getXPosition() + 50 < 100) {
                scoreBoard.updateScore(pipe);
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
            }
            
            // Small delay to control game speed (simulated)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}