/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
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
    
    /** Default game state - whether the game is running */
    private static final boolean DEFAULT_GAME_RUNNING = true;
    
    /** Indicates if the game is currently running */
    private boolean isGameRunning;

    /**
     * Constructor for Game class.
     * Initializes all game components with their default values.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isGameRunning = DEFAULT_GAME_RUNNING;
    }

    /**
     * Start the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        // Initialize the game state
        resetGame();
        
        // Main game loop - simplified for this implementation
        while (isGameRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one moves off screen
            if (pipe.getXPosition() < -50) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isGameRunning = false;
            }
            
            // Update score when bird passes the pipe
            // Simple condition: when bird crosses the pipe's x position
            if (bird.getXPosition() > pipe.getXPosition() + 50) {
                scoreBoard.updateScore();
            }
            
            // In a real game, we would add a delay here to control frame rate
            // For simplicity in this implementation, we're skipping that
        }
    }
    
    /**
     * Reset the game state to initial conditions.
     * This method resets the bird's position, pipe, and score.
     */
    private void resetGame() {
        // Reset bird position
        bird.setXPosition(100);
        bird.setYPosition(250);
        bird.setVelocity(0);
        
        // Reset pipe position and generate a new one
        pipe.setxPosition(400);
        pipe.generate();
        
        // Reset score
        scoreBoard.resetScore();
        
        // Set game to running state
        isGameRunning = DEFAULT_GAME_RUNNING;
    }
    
    /**
     * Handle the bird flapping action.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Get the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Get the bird object.
     * 
     * @return The bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Get the pipe object.
     * 
     * @return The pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
}