/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird object representing the player-controlled character */
    private Bird bird;
    
    /** The array of pipes currently in the game */
    private Pipe[] pipes;
    
    /** The collision detector responsible for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes allowed on screen at once */
    private static final int MAX_PIPES = 5;
    
    /** The x-position where new pipes are spawned */
    private static final double PIPE_SPAWN_X = 600.0;
    
    /** The interval between pipe spawns in game frames */
    private static final int PIPE_SPAWN_INTERVAL = 150;
    
    /** Frame counter for pipe spawning logic */
    private int frameCount;
    
    /** Flag indicating whether the game is over */
    private boolean gameOver;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
        this.gameOver = false;
        
        // Initialize the first pipe
        this.pipes[0] = new Pipe(PIPE_SPAWN_X);
    }
    
    /**
     * Starts the main game loop.
     * This method should be called to begin gameplay.
     */
    public void startGame() {
        // Game loop - simplified for demonstration purposes
        // In a real implementation, this would run continuously until game over
        while (!gameOver) {
            updateGame();
            
            // Simulate frame delay - in a real implementation,
            // this would be replaced by actual game loop timing
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the state of all game components for a single frame.
     * This method handles movement, collision detection, and scoring.
     */
    private void updateGame() {
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            if (pipe != null) {
                pipe.move();
            }
        }
        
        // Spawn new pipes periodically
        if (frameCount % PIPE_SPAWN_INTERVAL == 0) {
            spawnNewPipe();
        }
        
        // Remove pipes that have moved off-screen
        cleanupOffScreenPipes();
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes)) {
            gameOver = true;
        }
        
        // Update score (simplified logic - in a real implementation,
        // this would check if the bird passed a pipe)
        // For now, we'll just increment score every frame
        // This is just a placeholder - real implementation would check
        // if the bird has passed a pipe successfully
        scoreBoard.updateScore();
        
        frameCount++;
    }
    
    /**
     * Spawns a new pipe at the spawn position.
     * If all pipe slots are filled, replaces the oldest pipe.
     */
    private void spawnNewPipe() {
        // Find the first available slot for a new pipe
        for (int i = 0; i < MAX_PIPES; i++) {
            if (pipes[i] == null) {
                pipes[i] = new Pipe(PIPE_SPAWN_X);
                return;
            }
        }
        
        // If all slots are filled, replace the first pipe
        pipes[0] = new Pipe(PIPE_SPAWN_X);
    }
    
    /**
     * Removes pipes that have moved completely off-screen.
     */
    private void cleanupOffScreenPipes() {
        for (int i = 0; i < MAX_PIPES; i++) {
            if (pipes[i] != null && pipes[i].isOffScreen()) {
                pipes[i] = null;
            }
        }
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
     * Gets the bird object for use in rendering or input handling.
     *
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the array of pipes for use in rendering.
     *
     * @return the array of pipes
     */
    public Pipe[] getPipes() {
        return pipes;
    }
}