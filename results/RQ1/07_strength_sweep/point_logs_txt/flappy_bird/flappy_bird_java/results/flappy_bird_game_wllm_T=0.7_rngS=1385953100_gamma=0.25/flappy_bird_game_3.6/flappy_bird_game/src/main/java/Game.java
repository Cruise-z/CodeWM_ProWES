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
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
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
     * Start the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the pipe
        pipe.generate();
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen, if so, generate a new one
            if (pipe.getXPosition() < -50) {
                pipe.generate();
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe) || 
                collisionDetector.detectGroundOrCeilingCollision(bird)) {
                isRunning = false;
            }
            
            // Small delay to control game speed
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
     * Reset the game state.
     * This method resets the bird position, pipe, and score.
     */
    public void resetGame() {
        bird.setYPosition(250); // Reset bird to default Y position
        bird.setVelocity(0);    // Reset bird velocity
        pipe.setXPosition(400); // Reset pipe to default X position
        scoreBoard.resetScore(); // Reset score
    }
}