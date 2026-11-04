/**
 * Game orchestrates the main game loop and manages the interaction between
 * the bird, pipes, collision detection, and scoring system.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game speed */
    private static final int DEFAULT_GAME_SPEED = 100;

    /**
     * Constructor for Game class.
     * Initializes all game components.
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
        // Initialize the game state
        isRunning = true;
        
        // Generate the first pipe
        pipe.generate();
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen
            if (pipe.getXPosition() < -pipe.getWidth()) {
                // Generate a new pipe
                pipe.generate();
                
                // Update score
                scoreBoard.updateScore(pipe);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Game over
                isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(DEFAULT_GAME_SPEED);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Makes the bird flap.
     * This method is called when the player presses the space bar or clicks.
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
     * Clears the score and resets the bird and pipe positions.
     */
    public void resetGame() {
        scoreBoard.resetScore();
        bird.setYPosition(250); // Reset bird to default Y position
        bird.setVelocity(0);    // Reset bird velocity
        pipe.setXPosition(400); // Reset pipe to default X position
        pipe.setPassed(false);  // Reset pipe passed flag
    }
}