/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird movement, pipe generation and movement,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game window width */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /** Default game window height */
    private static final int GAME_WINDOW_HEIGHT = 400;
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(GAME_WINDOW_WIDTH);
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
                pipe = new Pipe(GAME_WINDOW_WIDTH);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (!pipe.isPassedBird() && pipe.getXPosition() + pipe.getPipeWidth() < bird.getXPosition()) {
                pipe.setPassedBird(true);
                scoreBoard.updateScore(true);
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