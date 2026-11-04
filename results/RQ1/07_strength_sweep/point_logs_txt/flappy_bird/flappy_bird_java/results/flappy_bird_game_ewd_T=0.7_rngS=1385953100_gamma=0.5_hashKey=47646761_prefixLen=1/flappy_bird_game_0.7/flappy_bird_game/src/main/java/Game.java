/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int GAME_WIDTH = 800;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
    /** Whether the game is running */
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
     * Initializes the game state and begins the game execution.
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
            
            // Update score when bird passes a pipe
            this.scoreBoard.updateScore(this.pipe);
            
            // Simulate game tick delay (for demonstration purposes)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Gets the bird in the game.
     *
     * @return the bird
     */
    public Bird getBird() {
        return this.bird;
    }
    
    /**
     * Gets the pipe in the game.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return this.pipe;
    }
    
    /**
     * Gets whether the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return this.isRunning;
    }
}