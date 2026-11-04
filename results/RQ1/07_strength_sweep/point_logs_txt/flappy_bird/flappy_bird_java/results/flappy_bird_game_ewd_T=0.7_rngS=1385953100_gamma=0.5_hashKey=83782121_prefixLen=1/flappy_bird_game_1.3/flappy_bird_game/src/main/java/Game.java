/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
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
    
    /** The game state indicating if the game is running. */
    private boolean isRunning;
    
    /** The interval between pipe generations in game ticks. */
    private static final int PIPE_GENERATION_INTERVAL = 100;
    
    /** The current tick count for game timing. */
    private int tickCount;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
        this.tickCount = 0;
    }

    /**
     * Starts the main game loop.
     * This method controls the game flow, updating game state and rendering.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate());
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (tickCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(Pipe.generate());
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score when passing pipes
            // For simplicity, we'll just increment score every frame
            // In a real implementation, this would be triggered when bird passes a pipe
            scoreBoard.updateScore();
            
            // Increment tick count
            tickCount++;
            
            // Small delay to control game speed (simulating frame rate)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is typically called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Checks if the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}