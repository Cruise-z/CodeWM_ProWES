/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird object in the game */
    private Bird bird;
    /** The pipe object in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    /** Score board for tracking and updating the player's score */
    private ScoreBoard scoreBoard;
    /** Flag indicating whether the game is running */
    private boolean isRunning;

    /**
     * Constructor for Game class.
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
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Update pipe position
            pipe.move();
            
            // Generate new pipe when current pipe goes off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
                // Update score when bird passes a pipe
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Handle game over
                isRunning = false;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}