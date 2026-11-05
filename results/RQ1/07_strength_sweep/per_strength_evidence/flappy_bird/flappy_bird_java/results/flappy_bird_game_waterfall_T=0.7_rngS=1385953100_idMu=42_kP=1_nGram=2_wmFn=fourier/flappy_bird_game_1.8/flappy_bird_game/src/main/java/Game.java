/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking and updating the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /**
     * Constructor initializes all game components.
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
        this.isRunning = true;
        
        // Main game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (this.pipe.isOffScreen()) {
                this.pipe.generate();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            if (!this.pipe.isPassed() && this.pipe.getXPosition() + 50 < this.bird.getXPosition()) {
                this.scoreBoard.updateScore();
                this.pipe.markAsPassed();
            }
            
            // In a real implementation, we would add a small delay here
            // to control the frame rate, e.g., Thread.sleep(16); for ~60 FPS
        }
    }
}