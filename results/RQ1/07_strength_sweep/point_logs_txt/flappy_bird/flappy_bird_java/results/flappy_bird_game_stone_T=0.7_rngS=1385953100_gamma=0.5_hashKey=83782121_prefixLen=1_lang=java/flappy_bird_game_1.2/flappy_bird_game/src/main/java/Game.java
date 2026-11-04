/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score tracking.
 */
public class Game {
    /** The bird object in the game */
    private Bird bird;
    
    /** The pipe object in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 400;
    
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
            // Note: This is a simplified implementation for demonstration
            // In a real game, this would need more sophisticated logic
            // to detect when the bird actually passes through the pipe
            if (bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                scoreBoard.updateScore();
            }
            
            // For demonstration purposes, we'll add a small delay
            try {
                Thread.sleep(50); // Sleep for 50 milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * This method should be called when the player wants the bird to jump.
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
     * Resets the game state.
     * Clears the score and resets the bird and pipe positions.
     */
    public void resetGame() {
        scoreBoard.resetScore();
        bird = new Bird();
        pipe = new Pipe();
    }
}