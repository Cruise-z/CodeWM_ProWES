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
        
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                pipe.markAsPassed();
                scoreBoard.updateScore();
            }
            
            // Break the loop after one iteration for this simplified example
            // In a real implementation, this would run continuously until game over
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
     * Get the bird entity.
     *
     * @return bird entity
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Get the pipe entity.
     *
     * @return pipe entity
     */
    public Pipe getPipe() {
        return pipe;
    }
}