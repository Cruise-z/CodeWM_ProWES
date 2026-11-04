/**
 * Game orchestrates the main game loop and manages the state of all game elements.
 * It coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird object representing the player */
    private Bird bird;
    
    /** The pipe object representing obstacles */
    private Pipe pipe;
    
    /** The collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking player progress */
    private ScoreBoard scoreBoard;
    
    /** The ground level for collision detection */
    private static final double GROUND_Y = 550.0;
    
    /** Indicates if the game is currently running */
    private boolean isRunning;

    /**
     * Constructs a new Game instance initializing all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(400); // Initialize pipe at x=400
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Update pipe position
            pipe.move();
            
            // Check if bird passed the pipe
            if (pipe.hasPassed(0)) { // Bird x is always 0 in this simplified model
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, GROUND_Y)) {
                isRunning = false;
                break;
            }
            
            // In a real implementation, we would have a delay here to control frame rate
            // For example: try { Thread.sleep(16); } catch (InterruptedException e) { }
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the jump action.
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
     * Checks if the game is currently running.
     * 
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}