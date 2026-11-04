/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The list of pipes currently on screen */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game object interactions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for pipe generation timing */
    private int pipeGenerationCounter;

    /**
     * Creates a new game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.pipeGenerationCounter = 0;
    }

    /**
     * Starts the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipes.add(new Pipe(400));
        
        // Main game loop simulation
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Update all pipes
            for (int i = pipes.size() - 1; i >= 0; i--) {
                Pipe pipe = pipes.get(i);
                pipe.move();
                
                // Remove pipes that have moved off-screen
                if (pipe.isOffScreen()) {
                    pipes.remove(i);
                }
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(400));
                pipeGenerationCounter = 0;
            }
            
            // Check for collisions
            boolean collisionDetected = false;
            
            // Check collision with pipes
            for (Pipe pipe : pipes) {
                if (collisionDetector.detectPipeCollision(bird, pipe)) {
                    collisionDetected = true;
                    break;
                }
            }
            
            // Check collision with boundaries
            if (collisionDetector.detectBoundaryCollision(bird)) {
                collisionDetected = true;
            }
            
            // End game if collision detected
            if (collisionDetected) {
                isRunning = false;
                break;
            }
            
            // Update score when passing pipes
            for (Pipe pipe : pipes) {
                // Simple logic: when bird passes a pipe, increase score
                // In a real implementation, this would need to track which pipe was passed
                // For simplicity in this basic version, we just update score here
                // A more complete implementation would check if the bird has passed a pipe
                // by comparing bird's x position with pipe's x position
                if (pipe.getX() + pipe.getWidth() < 50 && pipe.getX() + pipe.getWidth() > 49) {
                    scoreBoard.updateScore();
                }
            }
            
            // For demonstration purposes, simulate a delay between game updates
            try {
                Thread.sleep(50); // 50ms delay per frame
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Gets the current bird object.
     *
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the list of pipes currently on screen.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }

    /**
     * Gets the current score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}