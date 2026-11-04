/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird object representing the player character. */
    private Bird bird;
    
    /** The list of pipes currently active in the game. */
    private Pipe[] pipes;
    
    /** The collision detector responsible for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard managing the current game score. */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes allowed on screen at once. */
    private static final int MAX_PIPES = 5;
    
    /** The interval at which new pipes are generated. */
    private static final double PIPE_GENERATION_INTERVAL = 150.0;
    
    /** The current x-coordinate for pipe generation. */
    private double pipeGenerationX;
    
    /** Flag indicating whether the game is running. */
    private boolean isRunning;

    /**
     * Constructs a new Game object initializing all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationX = 400.0;
        this.isRunning = false;
    }

    /**
     * Starts the game loop and initializes game state.
     * This method sets up the initial game conditions and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        // Initialize the first pipe
        generateNewPipe();
        
        // Game loop simulation
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move pipes
            movePipes();
            
            // Generate new pipes periodically
            if (pipeGenerationX <= 0) {
                generateNewPipe();
                pipeGenerationX = 400.0;
            } else {
                pipeGenerationX -= 3.0;
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score when passing through pipes
            updateScore();
            
            // Small delay to control game speed (simulating frame rate)
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Moves all pipes in the game to the left.
     * Removes pipes that have moved off-screen.
     */
    private void movePipes() {
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] != null) {
                pipes[i].move();
                
                // Remove pipes that are off-screen
                if (pipes[i].isOffScreen()) {
                    pipes[i] = null;
                }
            }
        }
    }

    /**
     * Generates a new pipe at the current pipe generation x-coordinate.
     * Reuses existing pipe slots or creates new ones if available.
     */
    private void generateNewPipe() {
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] == null) {
                pipes[i] = new Pipe(pipeGenerationX);
                break;
            }
        }
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method checks for successful pipe passage and increments the score accordingly.
     */
    private void updateScore() {
        // In a real implementation, this would check if bird passed through a pipe
        // For now, we'll just simulate score updates
        scoreBoard.updateScore();
    }
}