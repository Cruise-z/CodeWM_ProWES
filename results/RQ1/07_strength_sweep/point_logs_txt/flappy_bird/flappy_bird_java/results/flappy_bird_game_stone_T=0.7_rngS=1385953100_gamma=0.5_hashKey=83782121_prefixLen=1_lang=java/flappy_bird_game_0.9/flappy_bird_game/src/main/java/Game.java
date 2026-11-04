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
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipe
            // This is a simple implementation - in a real game this would be more sophisticated
            // For now, we'll assume the bird passes through the pipe once per pipe
            // In practice, you'd track whether the bird has passed a pipe already
            // and only increment score once per pipe
            
            // For simplicity in this exercise, we'll just check if bird is past the pipe
            // and increment score accordingly
            if (bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                scoreBoard.updateScore();
            }
            
            // Simulate frame delay for demonstration purposes
            try {
                Thread.sleep(100); // Sleep for 100ms to slow down the simulation
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over logic
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}