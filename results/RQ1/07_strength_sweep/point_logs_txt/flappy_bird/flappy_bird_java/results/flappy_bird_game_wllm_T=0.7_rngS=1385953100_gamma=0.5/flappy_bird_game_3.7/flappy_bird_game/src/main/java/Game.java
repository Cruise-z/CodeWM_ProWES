/**
 * Game class orchestrates the game flow by managing the bird, pipes,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Handles collision detection between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Manages the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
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
     * Starts the game loop.
     * This method sets up the initial state and begins the game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Initialize the first pipe
        this.pipe.generate(600); // Assuming screen height is 600
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate a new pipe when the current one goes off-screen
            if (this.pipe.isOffScreen()) {
                this.pipe.generate(600); // Reset pipe position
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false; // End game on collision
                break;
            }
            
            // Update score when bird passes through pipe
            // This is a simple implementation - in a real game you'd want to 
            // track when the bird actually passes the pipe
            // For now, we'll assume the score updates when the pipe moves past bird
            if (this.pipe.getXPosition() + this.pipe.getPipeWidth() < this.bird.getXPosition()) {
                this.scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Makes the bird flap upward.
     * This simulates the player pressing the space bar or clicking.
     */
    public void flap() {
        this.bird.flap();
    }

    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }

    /**
     * Resets the game state to initial conditions.
     */
    public void resetGame() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.scoreBoard.resetScore();
        this.isRunning = false;
    }
}