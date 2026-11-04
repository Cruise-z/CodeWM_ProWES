/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and managing interactions between game entities.
 */
public class Game {
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The pipe object representing obstacles */
    private Pipe pipe;
    
    /** Collision detector for checking collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking and updating the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and entering the game loop.
     * This method sets up the initial conditions and begins the game cycle.
     */
    public void startGame() {
        // Initialize the game state
        isRunning = true;
        
        // Generate the first pipe
        pipe.generate();
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen, generate a new one
            if (pipe.getXPosition() < -50) { // Assuming pipe width is 50
                pipe.generate();
                // Update score when passing a pipe
                scoreBoard.updateScore();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Handle collision - end game
                isRunning = false;
                break;
            }
            
            // Optional: Add a small delay to control game speed
            try {
                Thread.sleep(50); // Sleep for 50 milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over logic can be added here if needed
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}