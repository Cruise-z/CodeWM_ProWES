/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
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
    
    /** Default screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 500;
    
    /** Default screen width for boundary checking */
    private static final int SCREEN_WIDTH = 400;
    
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
        
        // Generate initial pipe
        this.pipe.generate();
        
        // Main game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Check if pipe is off screen
            if (this.pipe.isOffScreen()) {
                // Generate new pipe
                this.pipe.generate();
                
                // Update score when passing a pipe
                if (!this.pipe.isPassed()) {
                    this.scoreBoard.updateScore();
                    this.pipe.markAsPassed();
                }
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Check if bird hits the ground or ceiling
            if (this.bird.getYPosition() >= SCREEN_HEIGHT - 30 || 
                this.bird.getYPosition() <= 0) {
                this.isRunning = false;
                break;
            }
            
            // Simulate game loop delay for demonstration purposes
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}