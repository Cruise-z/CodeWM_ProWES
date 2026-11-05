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
        
        // Initialize the game state
        resetGame();
        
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
            
            // Update score when bird passes through pipe
            // Simple check: if bird's x position is greater than pipe's x position
            // and bird just passed the pipe
            if (bird.getXPosition() > pipe.getXPosition() + 50) {
                scoreBoard.updateScore();
            }
        }
    }

    /**
     * Reset the game state to initial conditions.
     * This method resets the bird's position, pipe position, and score.
     */
    private void resetGame() {
        // Reset bird position
        bird.setXPosition(100);
        bird.setYPosition(250);
        bird.setVelocity(0);
        
        // Reset pipe position and generate new pipe
        pipe.generate();
        
        // Reset score
        scoreBoard.resetScore();
    }

    /**
     * Get the current score of the player.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Get the current position of the bird.
     *
     * @return bird's y position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }

    /**
     * Get the current position of the pipe.
     *
     * @return pipe's x position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }

    /**
     * Get the current height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return pipe.getTopPipeHeight();
    }

    /**
     * Get the current height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return pipe.getBottomPipeHeight();
    }

    /**
     * Trigger the bird to flap.
     * This simulates the player pressing the space bar or clicking.
     */
    public void flap() {
        bird.flap();
    }
}