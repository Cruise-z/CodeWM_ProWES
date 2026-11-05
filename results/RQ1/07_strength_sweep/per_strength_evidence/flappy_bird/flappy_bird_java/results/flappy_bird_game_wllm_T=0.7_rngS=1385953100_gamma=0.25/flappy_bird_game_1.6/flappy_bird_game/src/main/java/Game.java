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
     * Starts the game loop.
     * This method orchestrates the game flow including bird movement,
     * pipe movement and generation, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the game state
        isGameRunning = DEFAULT_GAME_RUNNING;
        
        // Main game loop
        while (isGameRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one moves off-screen
            if (pipe.getXPosition() < -50) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isGameRunning = false;
                break;
            }
            
            // Update score when bird passes through the pipe
            // Simple condition: if bird's x position is greater than pipe's x position
            // and bird has just passed the pipe
            if (bird.getXPosition() > pipe.getXPosition() + 50) {
                scoreBoard.updateScore();
            }
        }
    }

    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Resets the game state to initial conditions.
     * This includes resetting the bird's position, pipe position, and score.
     */
    public void resetGame() {
        bird.setYPosition(250); // Reset bird to default Y position
        bird.setVelocity(0);    // Reset bird's velocity
        pipe.setXPosition(400); // Reset pipe to default X position
        scoreBoard.resetScore(); // Reset score
    }
}