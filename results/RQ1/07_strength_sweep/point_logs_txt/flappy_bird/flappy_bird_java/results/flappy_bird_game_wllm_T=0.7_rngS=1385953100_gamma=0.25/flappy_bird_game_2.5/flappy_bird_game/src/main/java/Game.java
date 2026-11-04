/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the game state, coordinates between different entities,
 * and controls the game flow.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector to check for collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board to manage the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 400;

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
     * Start the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize pipe
        pipe.generate();
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen, if so generate a new one
            if (pipe.getXPosition() < -52) { // Pipe width is 52
                pipe.generate();
                scoreBoard.updateScore(); // Increment score when bird passes pipe
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false; // End game on collision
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
     * Make the bird flap.
     * This method triggers the bird's flap action.
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Check if the game is currently running.
     *
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}