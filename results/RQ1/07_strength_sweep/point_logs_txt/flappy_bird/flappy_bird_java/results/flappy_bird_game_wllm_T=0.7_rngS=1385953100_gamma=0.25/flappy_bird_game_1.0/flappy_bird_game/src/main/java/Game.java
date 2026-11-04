/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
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
     * Start the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        // Initialize game state
        this.isRunning = true;
        
        // Generate initial pipe
        pipe.generate();
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen
            if (pipe.getXPosition() < -52) { // PIPE_WIDTH = 52
                pipe.generate();
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Make the bird flap upward.
     * This method triggers the bird's jump action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Get the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Check if the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}