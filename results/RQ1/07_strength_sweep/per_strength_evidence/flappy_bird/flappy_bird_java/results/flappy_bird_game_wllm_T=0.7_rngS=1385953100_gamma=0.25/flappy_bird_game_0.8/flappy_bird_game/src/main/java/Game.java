/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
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
     * Starts the game loop.
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, if so, generate a new one
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Handle collision (game over)
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            // This is a simplified check - in a real implementation,
            // you'd want to track when the bird actually passes a pipe
            // For now, we'll just increment score each frame for demonstration
            scoreBoard.updateScore();
            
            // Small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}