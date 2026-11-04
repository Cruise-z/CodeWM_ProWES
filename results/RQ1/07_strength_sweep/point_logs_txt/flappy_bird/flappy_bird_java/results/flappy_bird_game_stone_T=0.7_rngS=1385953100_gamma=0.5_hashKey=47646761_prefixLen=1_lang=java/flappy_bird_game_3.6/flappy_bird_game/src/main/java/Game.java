/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score tracking.
 */
public class Game {
    
    /** Default screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** Default screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Bird instance */
    private Bird bird;
    
    /** Pipe instance */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing game score */
    private ScoreBoard scoreBoard;
    
    /** Screen height for boundary checking */
    private final int screenHeight;
    
    /** Screen width for boundary checking */
    private final int screenWidth;
    
    /** Indicates if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default screen dimensions.
     */
    public Game() {
        this(DEFAULT_SCREEN_HEIGHT, DEFAULT_SCREEN_WIDTH);
    }
    
    /**
     * Constructs a new Game with specified screen dimensions.
     *
     * @param screenHeight Height of the screen
     * @param screenWidth Width of the screen
     */
    public Game(int screenHeight, int screenWidth) {
        this.screenHeight = screenHeight;
        this.screenWidth = screenWidth;
        this.isRunning = false;
        initializeGameComponents();
    }
    
    /**
     * Initializes all game components.
     */
    private void initializeGameComponents() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector(screenHeight, screenWidth);
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * Initializes game components and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if needed
            if (pipe.isOffScreen(screenWidth)) {
                pipe = new Pipe();
            }
            
            // Check if bird has passed the pipe
            if (pipe.checkPassed(bird.getXPosition())) {
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectPipeCollision(bird, pipe) || 
                collisionDetector.detectBoundaryCollision(bird)) {
                isRunning = false;
            }
            
            // For demonstration purposes, we'll add a small delay
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap (jump).
     * This method is called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird instance.
     *
     * @return bird instance
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe instance.
     *
     * @return pipe instance
     */
    public Pipe getPipe() {
        return pipe;
    }
}