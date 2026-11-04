/**
 * Game class orchestrates the Flappy Bird game.
 * This class manages the game lifecycle and coordinates between different game entities.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe entity in the game */
    private Pipe pipe;
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking game score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the Flappy Bird game.
     * This method contains the main game loop and logic.
     */
    public void startGame() {
        // Initialize game state
        boolean gameRunning = true;
        
        // Main game loop
        while (gameRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off-screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                gameRunning = false;
            }
            
            // Update score when bird passes a pipe
            // Note: This is a simplified implementation for demonstration
            // In a real game, this would need more sophisticated logic
            // to determine when the bird actually passes a pipe
            scoreBoard.updateScore();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Print final score when game ends
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}