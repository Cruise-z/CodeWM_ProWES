/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird object representing the player-controlled character */
    private Bird bird;
    
    /** The pipe object(s) that the bird must navigate through */
    private Pipe[] pipes;
    
    /** The collision detector responsible for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard that tracks and updates the player's score */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes to manage simultaneously */
    private static final int MAX_PIPES = 5;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        
        // Initialize pipes with default positions
        for (int i = 0; i < MAX_PIPES; i++) {
            this.pipes[i] = new Pipe(600.0 + i * 200.0);
        }
    }
    
    /**
     * Starts the game loop and manages the game lifecycle.
     * This method should be called to begin the game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move pipes
            for (Pipe pipe : this.pipes) {
                pipe.move();
                
                // Reset pipe position if it goes off screen
                if (pipe.isOffScreen()) {
                    pipe.resetPosition();
                    pipe.generate();
                }
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipes)) {
                this.isRunning = false;
                break;
            }
            
            // Update score (simple implementation - could be enhanced)
            // In a real implementation, we would check if the bird passed a pipe
            // For now, we'll just update score based on time or other criteria
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20); // ~50 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}