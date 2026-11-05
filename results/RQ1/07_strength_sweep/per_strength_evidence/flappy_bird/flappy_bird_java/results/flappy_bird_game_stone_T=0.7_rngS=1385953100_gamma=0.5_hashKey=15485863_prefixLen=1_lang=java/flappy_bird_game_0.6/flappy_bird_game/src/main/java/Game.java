/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_WINDOW_HEIGHT, DEFAULT_WINDOW_WIDTH);
    }
    
    /**
     * Constructs a new Game with custom settings.
     *
     * @param windowHeight The height of the game window
     * @param windowWidth The width of the game window
     */
    public Game(int windowHeight, int windowWidth) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector(windowHeight, windowWidth);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(windowHeight);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, if so, generate a new one
            if (pipe.isOffScreen()) {
                pipe.generate(windowHeight);
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
            }
            
            // Small delay to control game speed (simulating game loop timing)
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
     * This method is called when the player triggers a flap action.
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
     * Gets the bird object.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe object.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
    }
}