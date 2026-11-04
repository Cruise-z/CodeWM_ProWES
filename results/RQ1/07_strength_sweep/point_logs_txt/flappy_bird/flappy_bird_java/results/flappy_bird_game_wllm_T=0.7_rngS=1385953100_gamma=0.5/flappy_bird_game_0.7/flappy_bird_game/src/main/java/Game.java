/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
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
     * Start the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate();
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen and generate a new one
            if (pipe.getXPosition() + 52 < 0) {
                pipe.generate();
                // Update score when passing a pipe
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
            }
            
            // In a real implementation, we would have a delay here to control game speed
            // For now, we'll just break after one iteration for simplicity
            break;
        }
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Get the bird's current position.
     *
     * @return bird's y position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Get the pipe's current position.
     *
     * @return pipe's x position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }
    
    /**
     * Make the bird flap.
     */
    public void flap() {
        bird.flap();
    }
}