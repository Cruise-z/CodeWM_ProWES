/**
 * Game orchestrates the main game flow.
 * This class manages the game state, including the bird, pipes,
 * collision detection, and scoring.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacles in the game */
    private Pipe pipe;
    
    /** Handles collision detection */
    private CollisionDetector collisionDetector;
    
    /** Manages the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;

    /**
     * Constructs a new Game instance with default components.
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
     * This method initializes the game state and begins the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate();
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, if so, generate a new one
            if (pipe.isOffScreen()) {
                pipe.generate();
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
        }
    }
}