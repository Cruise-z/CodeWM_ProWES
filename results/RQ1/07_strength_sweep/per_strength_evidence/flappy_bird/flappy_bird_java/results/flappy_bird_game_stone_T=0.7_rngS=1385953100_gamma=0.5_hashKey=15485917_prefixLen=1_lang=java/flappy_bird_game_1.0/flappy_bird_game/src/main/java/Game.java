/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class handles the coordination between the bird, pipes, collision detection,
 * and score management.
 */
public class Game {
    
    /** The bird object in the game. */
    private Bird bird;
    
    /** The pipe object in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** Indicates whether the game is running. */
    private boolean isRunning;
    
    /**
     * Constructs a new Game instance and initializes all game components.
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
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // In a real implementation, this would be a proper game loop
        // For this exercise, we'll simulate a simple game tick
        gameTick();
    }
    
    /**
     * Performs a single game tick, updating all game elements.
     * This simulates one frame of the game loop.
     */
    private void gameTick() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe = new Pipe(400);
        }
        
        // Check for collision
        if (collisionDetector.detectCollision()) {
            isRunning = false;
            return;
        }
        
        // Update score if bird passes the pipe
        scoreBoard.updateScore(pipe);
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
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