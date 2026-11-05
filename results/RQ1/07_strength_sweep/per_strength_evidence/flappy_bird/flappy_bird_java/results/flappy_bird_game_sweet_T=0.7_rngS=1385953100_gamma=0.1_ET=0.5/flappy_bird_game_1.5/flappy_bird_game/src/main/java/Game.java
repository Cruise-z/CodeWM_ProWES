/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Detector for collision events */
    private CollisionDetector collisionDetector;
    
    /** Manager for game scoring */
    private ScoreBoard scoreBoard;
    
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default ceiling height */
    private static final int DEFAULT_CEILING_HEIGHT = 0;
    
    /** Default ground height */
    private static final int DEFAULT_GROUND_HEIGHT = 600;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector(
            DEFAULT_WINDOW_HEIGHT, 
            DEFAULT_WINDOW_WIDTH, 
            DEFAULT_CEILING_HEIGHT, 
            DEFAULT_GROUND_HEIGHT
        );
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
            
            // Generate a new pipe if the current one has moved off-screen
            if (pipe.getXPosition() < -50) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
            
            // Brief pause to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}