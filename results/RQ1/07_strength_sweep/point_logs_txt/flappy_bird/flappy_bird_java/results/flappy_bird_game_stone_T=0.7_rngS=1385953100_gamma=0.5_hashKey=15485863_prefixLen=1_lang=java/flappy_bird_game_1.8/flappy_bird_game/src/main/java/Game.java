/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Detector for collisions between bird and pipes/ground */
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
        simulateGameStep();
    }
    
    /**
     * Simulates a single step in the game.
     * This method demonstrates how the different game components interact.
     * In a full implementation, this would be part of a continuous game loop.
     */
    private void simulateGameStep() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes the pipe
        // This is a simplified check - in reality, this would be more sophisticated
        if (!collision && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            scoreBoard.updateScore();
        }
        
        // Handle game over condition
        if (collision) {
            isRunning = false;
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