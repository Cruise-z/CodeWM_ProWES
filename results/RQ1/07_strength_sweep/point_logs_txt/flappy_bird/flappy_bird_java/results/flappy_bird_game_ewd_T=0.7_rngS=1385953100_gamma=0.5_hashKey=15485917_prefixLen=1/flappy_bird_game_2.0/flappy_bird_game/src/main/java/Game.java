/**
 * Game orchestrates the core game logic for Flappy Bird.
 * This class manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipe obstacle in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running. */
    private boolean isRunning;
    
    /** The initial x position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The distance between pipes. */
    private static final int PIPE_GAP = 150;

    /**
     * Constructs a new Game object and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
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
        // For this exercise, we'll simulate a simple game tick
        simulateGameTick();
    }
    
    /**
     * Simulates a single game tick.
     * This method updates all game elements and checks for collisions and scoring.
     */
    private void simulateGameTick() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe when the current one goes off screen
        if (pipe.isOffScreen()) {
            pipe = new Pipe(INITIAL_PIPE_X);
        }
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes through pipe
        // Note: This is a simplified implementation for the exercise
        // In a real game, this would need more sophisticated logic
        if (!collision && pipe.getXPosition() + pipe.getWidth() < 50) {
            scoreBoard.updateScore();
        }
        
        // Handle game over condition
        if (collision) {
            isRunning = false;
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     * @return The current score.
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Checks if the game is currently running.
     * @return true if the game is running, false otherwise.
     */
    public boolean isRunning() {
        return isRunning;
    }
}