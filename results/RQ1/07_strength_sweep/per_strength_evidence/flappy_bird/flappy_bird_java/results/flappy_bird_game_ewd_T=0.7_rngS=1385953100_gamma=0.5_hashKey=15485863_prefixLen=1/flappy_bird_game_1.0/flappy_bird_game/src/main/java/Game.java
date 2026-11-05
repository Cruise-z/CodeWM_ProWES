/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipes in the game */
    private Pipe[] pipes;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default number of pipes to manage */
    private static final int MAX_PIPES = 10;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        
        // Initialize pipes array with null values
        for (int i = 0; i < MAX_PIPES; i++) {
            pipes[i] = null;
        }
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
            
            // Move pipes
            movePipes();
            
            // Generate new pipes
            generatePipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            updateScore();
            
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
     * Moves all existing pipes to the left.
     */
    private void movePipes() {
        for (int i = 0; i < MAX_PIPES; i++) {
            if (pipes[i] != null) {
                pipes[i].move();
                
                // Remove pipes that have moved off screen
                if (pipes[i].isOffScreen()) {
                    pipes[i] = null;
                }
            }
        }
    }
    
    /**
     * Generates new pipes when needed.
     */
    private void generatePipes() {
        // Find an empty slot to place a new pipe
        for (int i = 0; i < MAX_PIPES; i++) {
            if (pipes[i] == null) {
                pipes[i] = new Pipe();
                pipes[i].generate();
                break;
            }
        }
    }
    
    /**
     * Updates the score when the bird passes pipes.
     */
    private void updateScore() {
        // Check each pipe to see if bird has passed it
        for (int i = 0; i < MAX_PIPES; i++) {
            if (pipes[i] != null && !pipes[i].isPassed()) {
                // Simple check: if bird's x position is greater than pipe's x position,
                // we consider the bird has passed the pipe
                if (bird.getXPosition() > pipes[i].getXPosition()) {
                    pipes[i].setPassed();
                    scoreBoard.updateScore();
                }
            }
        }
    }
}