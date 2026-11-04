/**
 * Game orchestrates the main game loop and manages all game components.
 * This class coordinates the bird movement, pipe generation and movement,
 * collision detection, and score tracking.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The list of pipes currently in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The ground Y coordinate for collision detection. */
    private static final double GROUND_Y = 500.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation timing. */
    private int frameCount;

    /**
     * Creates a new Game instance and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
    }

    /**
     * Starts the game loop and manages game state.
     * This method handles the main game logic including:
     * - Bird movement
     * - Pipe movement and generation
     * - Collision detection
     * - Score updates
     */
    public void startGame() {
        // Initialize with first pipe
        pipes.add(Pipe.generate());
        
        // Main game loop (simplified for this exercise)
        // In a real implementation, this would run continuously until game over
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes periodically
        frameCount++;
        if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
            pipes.add(Pipe.generate());
        }
        
        // Remove pipes that have moved off-screen
        pipes.removeIf(pipe -> pipe.getX() + pipe.getWidth() < 0);
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes, GROUND_Y)) {
            // Handle game over (in a full implementation, this would trigger game over logic)
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
            return;
        }
        
        // Update score for passed pipes
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && pipe.getX() + pipe.getWidth() < bird.getX()) {
                pipe.setPassed();
                scoreBoard.updateScore(true);
            }
        }
        
        // Print current score for demonstration
        System.out.println("Current Score: " + scoreBoard.getScore());
    }
}