/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** Default screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    /** Default screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    /** Default frames per second */
    private static final int DEFAULT_FPS = 60;

    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the score */
    private ScoreBoard scoreBoard;

    /** Screen width */
    private int screenWidth;
    /** Screen height */
    private int screenHeight;
    /** Frames per second */
    private int fps;

    /**
     * Constructor to initialize the game with default settings.
     */
    public Game() {
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.fps = DEFAULT_FPS;
        
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        // Initialize the first pipe
        pipe.generate(screenWidth, screenHeight);
        
        // Game loop
        while (true) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, if so, generate a new one
            if (pipe.isOffScreen(screenWidth)) {
                pipe.generate(screenWidth, screenHeight);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, screenWidth, screenHeight)) {
                // Handle game over - for simplicity, we'll just break the loop
                break;
            }
            
            // Update score
            scoreBoard.updateScore(bird, pipe, screenWidth, screenHeight);
            
            // For demonstration purposes, we'll simulate a delay
            try {
                Thread.sleep(1000 / fps);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}