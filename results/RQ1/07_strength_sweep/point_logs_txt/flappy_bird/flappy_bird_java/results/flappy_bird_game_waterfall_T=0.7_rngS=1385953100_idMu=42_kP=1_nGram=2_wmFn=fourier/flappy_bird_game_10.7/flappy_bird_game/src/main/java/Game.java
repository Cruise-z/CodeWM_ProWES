/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for handling collision checks */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default height of the game screen */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }
    
    /**
     * Starts the game loop.
     * This method controls the main game execution flow.
     */
    public void startGame() {
        // Initialize the first pipe
        this.pipe.generate();
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Check if pipe is off screen
            if (this.pipe.isOffScreen()) {
                // Generate a new pipe
                this.pipe.generate();
                
                // Update score when passing a pipe
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                // Game over logic can be added here
                this.isRunning = false;
            }
            
            // Simple delay to control game speed (for demonstration purposes)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}