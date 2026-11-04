/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird object representing the player-controlled character */
    private Bird bird;
    
    /** The pipe object representing the obstacles in the game */
    private Pipe pipe;
    
    /** Collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Constructor initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop and manages the game lifecycle.
     * This method controls the sequence of game operations including:
     * - Moving the bird
     * - Moving and generating pipes
     * - Checking for collisions
     * - Updating the score
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe if current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            Pipe[] pipes = {pipe}; // Simplified for this implementation
            if (collisionDetector.detectCollision(bird, pipes)) {
                this.isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            boolean passed = pipe.isPassed(bird.getXPosition());
            scoreBoard.updateScore(passed);
            
            // For demonstration purposes, we'll break after one iteration
            // In a real implementation, this would run continuously until game over
            break;
        }
    }
}