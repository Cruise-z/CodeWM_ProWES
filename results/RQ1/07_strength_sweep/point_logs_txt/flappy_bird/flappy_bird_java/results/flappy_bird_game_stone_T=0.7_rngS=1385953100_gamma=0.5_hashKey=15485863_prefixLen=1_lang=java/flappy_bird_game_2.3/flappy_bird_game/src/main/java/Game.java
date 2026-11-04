/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, including bird movement, pipe generation and movement,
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
     * Constructs a new Game with default components.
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
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a simple sequence
        bird.move();
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.getXPosition() < -pipe.getPipeWidth()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            isRunning = false;
        }
        
        // Update score when bird passes through pipe
        // This is a simplified check - in reality, this would be more complex
        if (bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
            scoreBoard.updateScore();
        }
    }
    
    /**
     * Gets the current bird in the game.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the current pipe in the game.
     *
     * @return the pipe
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