/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It coordinates between the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for handling collision logic */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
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
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate new pipe when necessary
            if (this.pipe.isOffScreen()) {
                this.pipe.generate();
            }
            
            // Check if bird has passed the pipe
            if (this.pipe.isPassed(this.bird.getXPosition())) {
                this.scoreBoard.updateScore();
            }
            
            // Detect collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
            }
            
            // In a real implementation, we would add a small delay here
            // to control the frame rate, e.g., Thread.sleep(16); for ~60 FPS
        }
    }
}