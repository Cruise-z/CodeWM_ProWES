/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Detector for collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Manages the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize the game components.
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
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a simple sequence
        bird.move();
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.getXPosition() < -52) { // Assuming PIPE_WIDTH = 52
            pipe.generate();
        }
        
        // Check for collision
        if (collisionDetector.detectCollision(bird, pipe)) {
            isRunning = false;
        }
        
        // Update score if bird passes the pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + 52) {
            scoreBoard.updateScore();
            pipe.setPassed();
        }
    }
    
    /**
     * Gets the current bird in the game.
     *
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the current pipe in the game.
     *
     * @return the pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Gets the current score board.
     *
     * @return the score board object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
    
    /**
     * Gets whether the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}