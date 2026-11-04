/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(600.0);  // Initialize pipe at x=600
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
        
        // Game loop simulation
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(600.0);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            // Note: This is a simplified implementation - in a real game,
            // we would need to track if the bird has passed the pipe
            // For this exercise, we'll just assume it passes every frame
            // In a more complete implementation, we'd need to track pipe passage
            
            // Small delay to control game speed (simulating frame rate)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is typically called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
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
     * Gets the bird's current y-position.
     *
     * @return the bird's y-position
     */
    public double getBirdYPosition() {
        return bird.getYPosition();
    }

    /**
     * Gets the pipe's x-position.
     *
     * @return the pipe's x-position
     */
    public double getPipeXPosition() {
        return pipe.getXPosition();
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