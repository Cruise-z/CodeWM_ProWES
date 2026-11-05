/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    /** Default screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** The bird in the game */
    private final Bird bird;
    /** The pipes in the game */
    private final java.util.List<Pipe> pipes;
    /** Collision detector for detecting collisions */
    private final CollisionDetector collisionDetector;
    /** Score board for tracking the player's score */
    private final ScoreBoard scoreBoard;
    /** Screen width */
    private final int screenWidth;
    /** Screen height */
    private final int screenHeight;
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize first pipe
        pipes.add(Pipe.generate(screenHeight));
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < 200) {
                pipes.add(Pipe.generate(screenHeight));
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(pipe -> pipe.isOffScreen(screenWidth));
            
            // Check for collisions
            if (collisionDetector.detectGroundCollision(bird) ||
                collisionDetector.detectCeilingCollision(bird) ||
                collisionDetector.detectPipeCollision(bird, pipes.get(0))) {
                isRunning = false;
            }
            
            // Update score when bird passes a pipe
            for (Pipe pipe : pipes) {
                if (pipe.hasPassed(bird.getXPosition())) {
                    pipe.markAsPassed();
                    scoreBoard.updateScore();
                }
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}