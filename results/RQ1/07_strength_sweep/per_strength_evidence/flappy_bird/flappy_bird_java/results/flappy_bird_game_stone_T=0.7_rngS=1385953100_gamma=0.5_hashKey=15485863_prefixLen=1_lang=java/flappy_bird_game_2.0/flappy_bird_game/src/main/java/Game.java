/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and managing interactions between game entities.
 */
public class Game {
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The pipe object representing obstacles in the game */
    private Pipe pipe;
    
    /** Collision detector to check for collisions between game objects */
    private CollisionDetector collisionDetector;
    
    /** Score board to track and update the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game instance with default components.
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
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate();
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen, if so generate a new one
            if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                pipe.generate();
                // Update score when bird passes through pipe
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // In a real implementation, we would have a delay here to control frame rate
            // For simplicity, we'll just add a small pause
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over - print final score
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}