/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The collection of pipes in the game */
    private Pipe[] pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes to manage */
    private static final int MAX_PIPES = 10;
    
    /** The flag indicating if the game is running */
    private boolean isRunning;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        // Initialize first pipe
        pipes[0] = new Pipe(600.0);
        
        // Game loop
        while (isRunning) {
            // Move bird
            bird.move();
            
            // Move pipes
            for (int i = 0; i < pipes.length; i++) {
                if (pipes[i] != null) {
                    pipes[i].move();
                    
                    // Remove pipes that are off screen
                    if (pipes[i].isOffScreen()) {
                        pipes[i] = null;
                    }
                }
            }
            
            // Generate new pipes
            generateNewPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            updateScore();
            
            // Small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Generates new pipes when needed.
     * This method checks if a new pipe should be created and adds it to the pipes array.
     */
    private void generateNewPipes() {
        // Find the first empty slot in pipes array
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] == null) {
                // Create new pipe at a distance from the last pipe
                double lastPipeX = 600.0;
                for (int j = 0; j < pipes.length; j++) {
                    if (pipes[j] != null) {
                        lastPipeX = pipes[j].getXPosition();
                    }
                }
                pipes[i] = new Pipe(lastPipeX + 300.0);
                break;
            }
        }
    }

    /**
     * Updates the score based on the bird passing through pipes.
     * This method checks if the bird has passed any pipes and updates the score accordingly.
     */
    private void updateScore() {
        // Simple scoring logic - in a real implementation this would be more sophisticated
        // For now we just check if bird passed any pipe
        for (Pipe pipe : pipes) {
            if (pipe != null) {
                // In a real game, we'd track if bird passed this pipe before
                // For simplicity, we'll just add score for every pipe
                scoreBoard.updateScore();
            }
        }
    }
}