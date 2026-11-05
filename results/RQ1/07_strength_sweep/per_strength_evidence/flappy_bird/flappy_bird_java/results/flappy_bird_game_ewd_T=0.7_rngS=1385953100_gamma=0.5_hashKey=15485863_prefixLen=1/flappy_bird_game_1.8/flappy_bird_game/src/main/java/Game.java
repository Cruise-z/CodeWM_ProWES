/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacles in the game */
    private Pipe pipe;
    
    /** Detector for collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Manages the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default screen height for game boundaries */
    private static final int SCREEN_HEIGHT = 500;
    
    /** Default screen width for game boundaries */
    private static final int SCREEN_WIDTH = 400;
    
    /** Minimum height for pipes */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** Maximum height for pipes */
    private static final int MAX_PIPE_HEIGHT = 350;
    
    /**
     * Constructs a new Game with initialized components.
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
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(SCREEN_HEIGHT, MIN_PIPE_HEIGHT, MAX_PIPE_HEIGHT);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe when the current one goes off screen
            if (pipe.isOffScreen()) {
                pipe.generate(SCREEN_HEIGHT, MIN_PIPE_HEIGHT, MAX_PIPE_HEIGHT);
                // Update score when bird passes a pipe
                scoreBoard.updateScore(1);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Handle game over condition
                isRunning = false;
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
    
    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the jump action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Checks if the game is currently running.
     * 
     * @return true if game is running, false otherwise
     */
    public boolean isGameRunning() {
        return isRunning;
    }
}