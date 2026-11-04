/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle and coordinates between different game entities.
 */
public class Game {
    
    /** The bird object representing the player's character. */
    private Bird bird;
    
    /** The pipe object representing obstacles in the game. */
    private Pipe pipe;
    
    /** The collision detector responsible for detecting collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** Indicates whether the game is currently running. */
    private boolean isRunning;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The gap size between pipes. */
    private static final int PIPE_GAP = 150;
    
    /**
     * Constructs a new Game instance.
     * Initializes all game components.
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
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Move pipe
            pipe.move();
            
            // Generate new pipe when current one moves off screen
            if (pipe.getXPosition() < -pipe.getWidth()) {
                pipe = new Pipe(INITIAL_PIPE_X);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision()) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            scoreBoard.updateScore(pipe);
            
            // Small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}