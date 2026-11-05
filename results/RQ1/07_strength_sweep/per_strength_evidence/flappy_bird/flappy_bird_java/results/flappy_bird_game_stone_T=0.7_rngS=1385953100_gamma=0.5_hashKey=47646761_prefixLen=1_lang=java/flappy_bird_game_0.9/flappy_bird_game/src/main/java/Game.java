/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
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
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a simple game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            // Handle collision (e.g., end game)
            this.isRunning = false;
        }
        
        // Check if bird passed the pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + Pipe.PIPE_WIDTH) {
            pipe.setPassed();
            scoreBoard.updateScore();
        }
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird object.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe object.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Gets the collision detector.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the score board.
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