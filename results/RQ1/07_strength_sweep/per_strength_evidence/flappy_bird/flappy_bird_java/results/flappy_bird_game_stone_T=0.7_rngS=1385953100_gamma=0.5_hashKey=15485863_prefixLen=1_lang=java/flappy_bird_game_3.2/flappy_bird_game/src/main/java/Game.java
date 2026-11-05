/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 400;
    
    /** Default game screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for game objects */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** Current game state */
    private boolean isRunning;
    
    /** Game screen height */
    private int screenHeight;
    
    /** Game screen width */
    private int screenWidth;
    
    /**
     * Constructs a new Game object with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(screenHeight);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe needs to be regenerated
            if (pipe.isOffScreen()) {
                pipe.generate(screenHeight);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe) || 
                collisionDetector.detectGroundOrCeilingCollision(bird)) {
                isRunning = false;
                break;
            }
            
            // Update score
            scoreBoard.updateScore(bird, pipe);
            
            // Small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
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
}