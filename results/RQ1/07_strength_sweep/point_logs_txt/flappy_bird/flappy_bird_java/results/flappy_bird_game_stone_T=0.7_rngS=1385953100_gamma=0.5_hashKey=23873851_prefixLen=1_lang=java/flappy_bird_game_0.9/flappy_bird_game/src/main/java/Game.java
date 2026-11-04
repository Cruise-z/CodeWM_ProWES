/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle and coordinates between different game entities.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the score */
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
            
            // Generate a new pipe if the current one has moved off screen
            if (this.pipe.getXPosition() < -Pipe.PIPE_WIDTH) {
                this.pipe.generate();
            }
            
            // Check for collision
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (!this.pipe.hasPassedBird() && this.bird.getXPosition() > this.pipe.getXPosition() + Pipe.PIPE_WIDTH) {
                this.pipe.setPassedBird();
                this.scoreBoard.updateScore(true);
            }
        }
    }
}