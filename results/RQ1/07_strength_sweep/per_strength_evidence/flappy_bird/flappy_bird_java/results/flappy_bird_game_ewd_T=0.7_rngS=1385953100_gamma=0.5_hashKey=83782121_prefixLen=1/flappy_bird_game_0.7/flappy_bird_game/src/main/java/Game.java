/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird object in the game */
    private Bird bird;
    
    /** The pipe object in the game */
    private Pipe pipe;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game is currently running */
    private boolean isRunning;
    
    /** The initial x-position for pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /**
     * Creates a new game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one is off-screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(INITIAL_PIPE_X);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision()) {
                isRunning = false;
                break;
            }
            
            // Update score when passing a pipe
            scoreBoard.updateScore(pipe);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20); // Approximately 50 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}