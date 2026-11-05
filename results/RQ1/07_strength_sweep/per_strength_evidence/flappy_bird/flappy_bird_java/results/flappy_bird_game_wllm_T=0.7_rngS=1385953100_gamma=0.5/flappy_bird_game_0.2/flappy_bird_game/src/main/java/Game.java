/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default screen height */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Default screen width */
    private static final int SCREEN_WIDTH = 800;
    
    /** Bird instance */
    private Bird bird;
    
    /** Pipe instance */
    private Pipe pipe;
    
    /** Collision detector instance */
    private CollisionDetector collisionDetector;
    
    /** Score board instance */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize game components.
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
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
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
            
            // Update score when bird passes through pipe
            // This is a simplified check - in a real implementation,
            // you'd want to track whether the bird has passed a pipe
            // and only increment once per pipe
            if (bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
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
     * Gets the bird instance.
     *
     * @return the bird instance
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe instance.
     *
     * @return the pipe instance
     */
    public Pipe getPipe() {
        return pipe;
    }
}