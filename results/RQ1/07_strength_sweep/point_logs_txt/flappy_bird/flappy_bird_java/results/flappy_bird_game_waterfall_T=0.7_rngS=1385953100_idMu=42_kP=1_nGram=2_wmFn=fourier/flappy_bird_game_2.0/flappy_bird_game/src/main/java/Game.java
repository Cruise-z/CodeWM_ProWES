/**
 * Game class orchestrates the main game loop and manages the state of the Flappy Bird game.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game is currently running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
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
                this.pipe = new Pipe();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Update score if the bird passes the pipe
            if (!this.pipe.isPassed() && this.bird.getXPosition() > this.pipe.getXPosition() + 50) {
                this.pipe.setPassed();
                this.scoreBoard.updateScore();
            }
            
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