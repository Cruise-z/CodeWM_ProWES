/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Detector for collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Manages the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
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
     * This method initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a simple game flow
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe needs to be regenerated
            if (pipe.getXPosition() < -pipe.getPipeWidth()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            // This is a simplified check - in a real game, you'd track
            // whether the bird has passed a pipe since last score update
            // For this exercise, we'll just increment score on every frame
            // to demonstrate the concept
            scoreBoard.updateScore();
            
            // Break after a few iterations for demonstration purposes
            // In a real game, this would run until game over condition
            break;
        }
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird object in the game.
     *
     * @return The bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe object in the game.
     *
     * @return The pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
}