/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating,
 * and checking game states.
 */
public class Game {
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 400;
    
    /** Bird instance for game play */
    private Bird bird;
    
    /** Pipe instance for game play */
    private Pipe pipe;
    
    /** Collision detector for game logic */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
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
                
                // Update score when passing a pipe
                if (!pipe.isPassed()) {
                    scoreBoard.updateScore();
                    pipe.setPassed(true);
                }
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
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
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird instance.
     *
     * @return the bird instance
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe instance.
     *
     * @return the pipe instance
     */
    public Pipe getPipe() {
        return pipe;
    }
}