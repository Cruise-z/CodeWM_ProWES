/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe generation,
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
    
    /**
     * Constructs a new Game instance with default entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        // In a real implementation, this would contain the main game loop
        // For now, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe.generate();
            pipe.resetPassed();
        }
        
        // Check if bird passed the pipe
        if (pipe.checkPass(bird.getXPosition())) {
            scoreBoard.updateScore();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            // Handle collision (e.g., end game)
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
        }
        
        // Print current score for demonstration
        System.out.println("Current Score: " + scoreBoard.getScore());
    }
}