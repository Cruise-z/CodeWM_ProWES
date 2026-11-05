/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    /** Score board for tracking and updating the player's score */
    private ScoreBoard scoreBoard;
    /** Flag indicating whether the game is running */
    private boolean isRunning;

    /**
     * Constructor for Game.
     * Initializes all game components.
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
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        // Initialize game state
        isRunning = true;
        
        // Generate initial pipe
        pipe.generate(600); // Assuming screen height is 600
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Update pipe position
            pipe.move();
            
            // Check if pipe is off screen and generate a new one
            if (pipe.isOffScreen()) {
                pipe.generate(600); // Regenerate pipe with new height
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false; // End game on collision
                break;
            }
            
            // Update score when bird passes the pipe
            // This is a simplified check - in a real implementation,
            // you'd want to track when the bird actually passes the pipe
            // For now, we'll assume passing happens when pipe moves past bird
            if (pipe.getX() + pipe.getWidth() < bird.getX()) {
                scoreBoard.updateScore();
            }
            
            // In a real implementation, you would add a small delay here
            // to control the game speed, e.g., Thread.sleep(16); for ~60 FPS
        }
    }
}