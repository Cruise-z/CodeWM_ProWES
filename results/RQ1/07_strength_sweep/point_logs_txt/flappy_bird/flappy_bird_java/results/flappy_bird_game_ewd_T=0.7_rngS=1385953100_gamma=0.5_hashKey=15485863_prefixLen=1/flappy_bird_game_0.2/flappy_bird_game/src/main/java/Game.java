/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default screen height */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Default screen width */
    private static final int SCREEN_WIDTH = 800;
    
    /** Bird instance */
    private Bird bird;
    
    /** Pipe instance */
    private Pipe pipe;
    
    /** Collision detector instance */
    private CollisionDetector collisionDetector;
    
    /** Score board instance */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize game components.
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
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(SCREEN_HEIGHT);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, if so, generate a new one
            if (pipe.isOffScreen()) {
                pipe.generate(SCREEN_HEIGHT);
                // Update score when bird passes through pipe
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Handle collision - game over
                isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Makes the bird flap.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
}