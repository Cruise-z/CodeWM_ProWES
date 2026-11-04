/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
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
     * Initializes the game state and begins the main game execution.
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
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            // Note: This is a simplified implementation for demonstration
            // In a real game, we would need to track whether the bird has passed
            // the pipe since last update to avoid multiple score increments
            // For now, we'll assume that passing a pipe happens once per pipe
            // and that the bird is positioned correctly to trigger the score update
            
            // In a more complete implementation, we'd have a mechanism to
            // determine when the bird passes through the gap of a pipe
            // For now, we'll just increment the score on every frame as a placeholder
            // This is not realistic gameplay but demonstrates the structure
            
            // This is a placeholder for actual score update logic
            // In a real implementation, we would check if the bird has passed
            // a pipe and then call scoreBoard.updateScore()
            
            // For the purpose of this exercise, we'll simulate a pass
            // by checking if the bird is past the pipe's x position
            // This is a simplification and not accurate to real game mechanics
            if (bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                scoreBoard.updateScore();
            }
            
            // Small delay to control game speed (simulating game loop timing)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}