/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and checking for collisions.
 */
public class Game {
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe entity in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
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
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.isRunning = false;
    }
    
    /**
     * Constructs a new Game with specified window dimensions.
     *
     * @param windowHeight the height of the game window
     * @param windowWidth the width of the game window
     */
    public Game(int windowHeight, int windowWidth) {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector(windowHeight, windowWidth, 550, 0);
        this.scoreBoard = new ScoreBoard();
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Generate initial pipe
        pipe.generate(windowHeight);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen
            if (pipe.isOffScreen(windowWidth)) {
                // Generate a new pipe
                pipe.generate(windowHeight);
                
                // Update score
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Game over
                isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed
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
     * This simulates the bird jumping when the player presses a key.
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
     * Resets the game to its initial state.
     */
    public void resetGame() {
        bird = new Bird();
        pipe = new Pipe();
        scoreBoard.resetScore();
        pipe.generate(windowHeight);
        isRunning = false;
    }
}