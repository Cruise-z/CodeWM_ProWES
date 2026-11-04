/**
 * Game class orchestrates the main game loop and manages the state of all game components.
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
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** Default screen height */
    private static final int SCREEN_HEIGHT = 500;
    
    /** Default screen width */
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
        
        // Initial pipe generation
        this.pipe.generate();
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Check if pipe is off screen, if so generate a new one
            if (this.pipe.isOffScreen()) {
                this.pipe.generate();
            }
            
            // Check if bird has passed the pipe
            if (this.pipe.isPassed(this.bird.getXPosition())) {
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
            }
            
            // In a real implementation, we would add a small delay here
            // to control the frame rate. For now, we'll just continue the loop.
        }
    }
    
    /**
     * Triggers the bird to flap upward.
     */
    public void flap() {
        this.bird.flap();
    }
    
    /**
     * Gets the current score of the game.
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