/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The current pipe obstacle */
    private Pipe pipe;
    
    /** Collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** The initial x-position of the pipe */
    private static final double INITIAL_PIPE_X_POSITION = 600.0;

    /**
     * Constructs a new Game object and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X_POSITION);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // In a real implementation, this would contain a game loop
        // For this exercise, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe = new Pipe(INITIAL_PIPE_X_POSITION);
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            isRunning = false;
        }
        
        // Update score (simplified - in a real game this would happen when bird passes pipe)
        // This is just a placeholder for the core rule demonstration
        scoreBoard.updateScore();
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
     * Gets the collision detector used in the game.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the score board used in the game.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Checks if the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}