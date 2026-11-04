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
    
    /** Score board for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** Default height of the game screen */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int GAME_WIDTH = 400;
    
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
        
        // Initialize the first pipe
        this.pipe.generate();
        
        // Main game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate new pipe when current one goes off-screen
            if (this.pipe.getXPosition() + this.pipe.getWidth() < 0) {
                this.pipe.generate();
            }
            
            // Check if bird has passed the pipe
            boolean passed = this.pipe.isPassed(this.bird.getXPosition());
            if (passed) {
                this.scoreBoard.updateScore(true);
            }
            
            // Detect collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
            }
            
            // In a real implementation, we would add delay here to control game speed
            // For now, we'll just simulate a basic loop
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Triggers the bird to flap upward.
     */
    public void flap() {
        this.bird.flap();
    }
    
    /**
     * Gets the current score of the player.
     * 
     * @return current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Checks if the game is currently running.
     * 
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return this.isRunning;
    }
}