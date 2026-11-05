/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe obstacle in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructs a new Game instance with default game entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and runs the main game loop.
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
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                gameRunning = false;
            }
            
            // Update score when bird passes through pipe
            // Note: This is a simplified implementation - in a real game,
            // we would track whether the bird has passed a pipe
            // For now, we'll just update score every frame for demonstration
            scoreBoard.updateScore();
            
            // In a real implementation, we would have proper timing and rendering here
            // For this exercise, we'll simulate a simple game loop
            try {
                Thread.sleep(100); // Sleep for 100ms to control game speed
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}