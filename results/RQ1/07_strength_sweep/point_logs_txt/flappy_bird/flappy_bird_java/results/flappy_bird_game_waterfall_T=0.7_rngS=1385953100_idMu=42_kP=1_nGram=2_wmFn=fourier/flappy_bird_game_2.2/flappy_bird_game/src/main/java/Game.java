/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game is currently running */
    private boolean isRunning;
    
    /**
     * Constructor initializes all game components.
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
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // In a real implementation, this would contain the main game loop
        // For this exercise, we'll just demonstrate the orchestration
        
        // Move the bird
        this.bird.move();
        
        // Move the pipe
        this.pipe.move();
        
        // Generate a new pipe if needed
        if (this.pipe.isOffScreen()) {
            this.pipe = new Pipe();
        }
        
        // Check for collisions
        if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
            this.isRunning = false;
        }
        
        // Update score when bird passes a pipe
        this.scoreBoard.updateScore(this.pipe);
    }
    
    /**
     * Gets the current state of the game.
     * 
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return this.isRunning;
    }
    
    /**
     * Gets the current score of the player.
     * 
     * @return current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Gets the current position of the bird.
     * 
     * @return bird's y-coordinate position
     */
    public int getBirdYPosition() {
        return this.bird.getYPosition();
    }
    
    /**
     * Gets the current position and dimensions of the pipe.
     * 
     * @return pipe's x-coordinate position
     */
    public int getPipeXPosition() {
        return this.pipe.getXPosition();
    }
    
    /**
     * Gets the height of the top pipe.
     * 
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return this.pipe.getTopPipeHeight();
    }
    
    /**
     * Gets the height of the bottom pipe.
     * 
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return this.pipe.getBottomPipeHeight();
    }
}