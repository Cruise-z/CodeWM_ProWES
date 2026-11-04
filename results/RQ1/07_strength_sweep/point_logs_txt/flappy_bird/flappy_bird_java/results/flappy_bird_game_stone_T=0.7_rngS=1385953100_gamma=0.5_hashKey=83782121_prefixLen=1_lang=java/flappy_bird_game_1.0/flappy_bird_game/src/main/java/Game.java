/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score tracking.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions between bird and pipes */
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
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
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
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipe
            // This is a simple implementation - in a real game you'd want to track
            // when the bird actually passes through the pipe
            // For now, we'll just increment score every frame for demonstration
            scoreBoard.updateScore();
            
            // In a real implementation, you would add a delay here to control game speed
            // For example: try { Thread.sleep(16); } catch (InterruptedException e) { }
        }
    }
    
    /**
     * Makes the bird flap.
     * This method should be called when the player presses a key or clicks.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Resets the game to its initial state.
     * This method resets the bird position, pipe position, and score.
     */
    public void resetGame() {
        bird = new Bird();
        pipe = new Pipe();
        scoreBoard.resetScore();
        isRunning = false;
    }
}