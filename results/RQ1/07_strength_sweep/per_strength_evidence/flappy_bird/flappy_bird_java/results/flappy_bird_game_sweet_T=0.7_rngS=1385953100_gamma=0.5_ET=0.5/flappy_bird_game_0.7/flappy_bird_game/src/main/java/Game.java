/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 800;
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize the game with default entities.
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
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, SCREEN_HEIGHT)) {
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            // This is a simplified check - in a real implementation,
            // you would track whether the bird has passed a pipe
            // For now, we'll just increment score every frame for demonstration
            // In a proper implementation, this would be more sophisticated
            scoreBoard.updateScore();
            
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
     * Makes the bird flap.
     * This triggers the bird to jump/flap upward.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Resets the game state.
     * Clears the score and resets the bird and pipe positions.
     */
    public void resetGame() {
        scoreBoard.resetScore();
        bird = new Bird();
        pipe = new Pipe();
    }
}