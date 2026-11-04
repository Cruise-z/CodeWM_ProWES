/**
 * Game orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacles in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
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
        
        // In a real implementation, this would contain the game loop
        // For now, we'll just simulate a basic game flow
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (this.pipe.isOffScreen()) {
                this.pipe.generate();
            }
            
            // Check for collision
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                // In a real implementation, this would end the game
                this.isRunning = false;
            }
            
            // Check if bird passed the pipe
            if (!this.pipe.isPassed() && this.pipe.getXPosition() + 50 < this.bird.getXPosition()) {
                this.pipe.setPassed();
                this.scoreBoard.updateScore();
            }
            
            // Break the loop after one iteration for simplicity
            // In a real implementation, this would run continuously until game over
            break;
        }
    }
    
    /**
     * Gets the current bird in the game.
     *
     * @return the bird
     */
    public Bird getBird() {
        return this.bird;
    }
    
    /**
     * Gets the current pipe in the game.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return this.pipe;
    }
    
    /**
     * Gets the current score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return this.scoreBoard;
    }
    
    /**
     * Gets the current game status.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return this.isRunning;
    }
}