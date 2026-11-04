/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Detector for collisions between bird and pipes/ground */
    private CollisionDetector collisionDetector;
    
    /** Manages the score of the game */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default components.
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
     * Initializes the game state and begins the main game cycle.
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
            
            // Check if pipe has moved off screen
            if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                // Generate a new pipe
                pipe.generate();
                
                // Update score
                scoreBoard.updateScore(bird, pipe);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // End the game if collision occurs
                isRunning = false;
            }
            
            // In a real implementation, we would have a delay here to control frame rate
            // For simplicity, we'll just simulate the loop
        }
    }
}