/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_HEIGHT = 400;
    
    /** The bird in the game */
    private final Bird bird;
    /** The pipe in the game */
    private final Pipe pipe;
    /** Collision detector for detecting collisions */
    private final CollisionDetector collisionDetector;
    /** Score board for managing the score */
    private final ScoreBoard scoreBoard;
    
    /** Game width */
    private final int width;
    /** Game height */
    private final int height;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class with default settings.
     */
    public Game() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor for Game class with custom width and height.
     *
     * @param width game width
     * @param height game height
     */
    public Game(int width, int height) {
        this.width = width;
        this.height = height;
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
        
        // Initialize the first pipe
        pipe.generate();
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen
            if (pipe.isOffScreen()) {
                // Generate a new pipe
                pipe.generate();
                
                // Update score
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe) || 
                collisionDetector.detectBoundaryCollision(bird)) {
                // Game over
                isRunning = false;
            }
            
            // Optional: Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * Applies upward force to the bird when called.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Resets the game state.
     * Resets the bird position, pipe position, and score.
     */
    public void resetGame() {
        bird.flap(); // Reset bird position by flapping
        pipe.generate(); // Reset pipe position
        scoreBoard.resetScore(); // Reset score
    }
}