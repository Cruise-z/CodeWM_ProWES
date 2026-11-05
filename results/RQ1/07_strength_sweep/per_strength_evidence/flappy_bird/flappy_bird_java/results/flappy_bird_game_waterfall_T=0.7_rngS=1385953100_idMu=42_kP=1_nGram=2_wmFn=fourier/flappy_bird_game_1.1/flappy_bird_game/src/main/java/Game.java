/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for handling game collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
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
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // In a real implementation, this would contain the main game loop
        // For this exercise, we'll simulate a basic game flow
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate a new pipe when needed
            if (this.pipe.getXPosition() < -this.pipe.getWidth()) {
                this.pipe.generate();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            if (!this.pipe.isPassed() && this.bird.getXPosition() > this.pipe.getXPosition() + this.pipe.getWidth()) {
                this.pipe.setPassed();
                this.scoreBoard.updateScore();
            }
            
            // Break the loop for this simplified example
            // In a real game, this would run continuously until game over
            break;
        }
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
     * Gets the bird entity.
     *
     * @return bird entity
     */
    public Bird getBird() {
        return this.bird;
    }
    
    /**
     * Gets the pipe entity.
     *
     * @return pipe entity
     */
    public Pipe getPipe() {
        return this.pipe;
    }
}