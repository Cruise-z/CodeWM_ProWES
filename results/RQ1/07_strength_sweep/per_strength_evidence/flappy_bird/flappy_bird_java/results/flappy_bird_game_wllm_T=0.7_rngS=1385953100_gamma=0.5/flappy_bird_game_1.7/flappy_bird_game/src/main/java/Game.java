/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** Default game screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Bird instance for game play */
    private Bird bird;
    
    /** Pipe instance for game obstacles */
    private Pipe pipe;
    
    /** Collision detector for game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking player's score */
    private ScoreBoard scoreBoard;
    
    /** Current screen height */
    private int screenHeight;
    
    /** Current screen width */
    private int screenWidth;
    
    /** Flag to indicate if game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game loop.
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
            
            // Check if pipe is off screen and generate a new one
            if (pipe.isOffScreen()) {
                pipe.generate(screenHeight);
                scoreBoard.updateScore(); // Increment score when bird passes pipe
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, screenHeight)) {
                isRunning = false; // End game on collision
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap when called.
     * This method is typically called in response to user input.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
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
        pipe.generate(screenHeight);
        isRunning = true;
    }
}