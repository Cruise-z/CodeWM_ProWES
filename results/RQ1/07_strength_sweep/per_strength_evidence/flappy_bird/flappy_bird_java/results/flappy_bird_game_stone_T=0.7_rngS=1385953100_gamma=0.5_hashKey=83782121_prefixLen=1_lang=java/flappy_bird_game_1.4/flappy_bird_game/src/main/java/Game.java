/**
 * Game orchestrates the main game loop and manages all game components.
 * This class coordinates the bird movement, pipe generation and movement,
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
    
    /** The current game state indicating if the game is running. */
    private boolean isRunning;
    
    /** The initial x-position for new pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game processing.
     */
    public void startGame() {
        isRunning = true;
        int pipeGenerationCounter = 0;
        
        // Main game loop simulation
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score for pipes passed
            updateScoreForPassedPipes();
            
            // Add a small delay to control game speed (simulated)
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the score for each pipe that has been passed by the bird.
     * This method checks if the bird has passed a pipe and updates the score accordingly.
     */
    private void updateScoreForPassedPipes() {
        // For simplicity, we'll assume the bird passes pipes as they move past
        // In a real implementation, this would involve more precise collision tracking
        // Here, we just update score for demonstration purposes
        if (!pipes.isEmpty()) {
            Pipe firstPipe = pipes.get(0);
            if (firstPipe.getXPosition() + firstPipe.getWidth() < 50) { // Bird x position assumed to be 50
                scoreBoard.updateScore();
            }
        }
    }
}