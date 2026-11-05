/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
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
     * Starts the game loop.
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate a new pipe when the current one goes off screen
            if (this.pipe.getXPosition() < -80) {
                this.pipe.generate();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Update the score when the bird passes a pipe
            this.scoreBoard.updateScore(this.pipe);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}