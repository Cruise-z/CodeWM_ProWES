/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game state and coordinates between different game components.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipe in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the score. */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game is running. */
    private boolean isRunning;
    
    /**
     * Constructs a new Game instance.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(400); // Start pipe at x=400
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // In a real implementation, this would be a proper game loop
        // For this exercise, we'll simulate a simple game cycle
        bird.move();
        pipe.move();
        
        // Check for collision
        if (collisionDetector.detectCollision()) {
            isRunning = false;
        }
        
        // Update score if bird passes pipe
        scoreBoard.updateScore(pipe);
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