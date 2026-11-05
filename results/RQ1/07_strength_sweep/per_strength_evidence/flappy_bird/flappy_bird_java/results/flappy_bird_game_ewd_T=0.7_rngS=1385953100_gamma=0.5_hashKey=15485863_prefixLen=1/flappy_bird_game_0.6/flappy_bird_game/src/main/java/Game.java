/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class handles the game lifecycle including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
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
    }
    
    /**
     * Starts the game loop.
     * This method contains the core game logic including:
     * - Moving the bird
     * - Moving the pipe
     * - Generating new pipes
     * - Checking for collisions
     * - Updating the score
     */
    public void startGame() {
        // Initialize the game with a pipe
        pipe.generate(windowHeight);
        
        // Main game loop - simplified for this implementation
        // In a real game, this would be more complex with proper timing
        while (true) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, if so generate a new one
            if (pipe.isOffScreen()) {
                pipe.generate(windowHeight);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // In a real implementation, we would handle game over here
                break;
            }
            
            // Update score if bird passes the pipe
            // This is a simplified check - in reality, we'd want to track
            // whether the bird has passed a pipe since last score update
            // For now, just updating score every frame for demonstration
            scoreBoard.updateScore();
            
            // Break condition for demo purposes
            // In a real game, this would be replaced with proper game state management
            if (bird.getYPosition() > windowHeight) {
                break;
            }
        }
    }
}