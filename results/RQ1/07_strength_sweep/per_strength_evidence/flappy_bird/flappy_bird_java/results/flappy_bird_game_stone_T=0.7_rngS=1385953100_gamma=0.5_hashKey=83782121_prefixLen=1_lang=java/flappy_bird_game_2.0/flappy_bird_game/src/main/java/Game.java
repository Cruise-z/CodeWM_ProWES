/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The pipe obstacles in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking bird-pipe collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running. */
    private boolean isRunning;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 100;

    /**
     * Creates a new game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Move pipe
            pipe.move();
            
            // Generate new pipe if needed
            if (pipe.isOffScreen()) {
                pipe = new Pipe(INITIAL_PIPE_X);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            // For simplicity, we'll assume bird passes pipe when it moves past it
            // In a real implementation, this would need more precise logic
            if (pipe.getXPosition() + pipe.getWidth() < 50) { // Bird x position is assumed to be 50
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20); // Sleep for 20 milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}