/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and managing interactions between entities.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe entity in the game */
    private Pipe pipe;
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructs a new Game instance with default entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game loop.
     */
    public void startGame() {
        // Initialize the game state
        initializeGameState();
        
        // Main game loop
        while (!isGameOver()) {
            // Update the bird's position
            bird.move();
            
            // Update the pipe's position
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Handle game over logic here if needed
                break;
            }
            
            // Update score when bird passes through pipe
            // Simple logic: increment score when pipe moves past bird's x position
            // This is a basic implementation - more sophisticated scoring could be added
            if (pipe.getXPosition() + pipe.getPipeWidth() < bird.getXPosition()) {
                scoreBoard.updateScore();
            }
        }
    }
    
    /**
     * Initializes the game state.
     * Sets up initial conditions for the game.
     */
    private void initializeGameState() {
        // Reset the bird to initial position
        // Note: This might need adjustment based on actual game requirements
        // For now, we'll rely on Bird's constructor for default position
        
        // Reset the pipe to initial position
        pipe.generate();
        
        // Reset the score
        scoreBoard.resetScore();
    }
    
    /**
     * Checks if the game is over.
     * Determines whether the game should end based on collision or other conditions.
     * 
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // Basic game over condition: collision detected
        // Additional conditions can be added here if needed
        return collisionDetector.detectCollision(bird, pipe);
    }
}