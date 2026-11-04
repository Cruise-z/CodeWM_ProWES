/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 500;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Constructs a new Game instance with default entities.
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
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Handle collision - game over logic could go here
                isRunning = false;
            }
            
            // Update score when bird passes through pipe
            // This is a simple implementation - in a real game, you'd want to track
            // whether the bird has passed a pipe once
            // For now, we'll just increment score each frame when bird is past pipe
            // This is a simplification for the scope of this exercise
            
            // In a more complete implementation, you would:
            // 1. Track if the bird has passed a pipe
            // 2. Only increment score once per pipe
            // 3. Add visual feedback
            
            // For now, we'll just print the score to simulate updating
            System.out.println("Current Score: " + scoreBoard.getScore());
            
            // Small delay to control game speed
            try {
                Thread.sleep(50); // Sleep for 50 milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * This method is called when the player presses the spacebar or clicks.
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
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe object.
     *
     * @return the pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
}