/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * and detecting game over conditions.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 400;
    
    /** The bird in the game */
    private final Bird bird;
    /** The pipe in the game */
    private final Pipe pipe;
    /** Collision detector for game logic */
    private final CollisionDetector collisionDetector;
    /** Score board for tracking score */
    private final ScoreBoard scoreBoard;
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class.
     * Initializes all game components.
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
        
        // In a real implementation, this would contain the main game loop
        // For now, we'll simulate a basic game cycle
        while (isRunning) {
            // Update game state
            updateGameState();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
            }
            
            // Break the loop for this example
            break;
        }
    }
    
    /**
     * Updates the game state.
     * Moves the bird and pipe, generates new pipes, and updates score.
     */
    private void updateGameState() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Check if pipe is off screen
        if (pipe.isOffScreen()) {
            // Generate a new pipe
            pipe.generate();
        }
        
        // Update score if bird passes the pipe
        if (!pipe.hasPassedBird() && pipe.getXPosition() + pipe.getPipeWidth() < bird.getXPosition()) {
            scoreBoard.updateScore();
            pipe.setPassedBird(true);
        }
    }
}