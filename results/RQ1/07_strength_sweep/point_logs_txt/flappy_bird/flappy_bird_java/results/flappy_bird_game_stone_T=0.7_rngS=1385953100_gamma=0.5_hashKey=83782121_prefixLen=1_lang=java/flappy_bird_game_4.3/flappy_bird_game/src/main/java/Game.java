/**
 * Game orchestrates the main game loop and manages the state of all game components.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird object in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** The current game state. */
    private boolean isRunning;
    
    /** The interval between pipe generations in milliseconds. */
    private static final int PIPE_GENERATION_INTERVAL = 1500;
    
    /** The last time a pipe was generated. */
    private long lastPipeGenerationTime;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.lastPipeGenerationTime = 0;
    }

    /**
     * Starts the game loop.
     */
    public void startGame() {
        isRunning = true;
        long currentTime = System.currentTimeMillis();
        lastPipeGenerationTime = currentTime;
        
        // Game loop
        while (isRunning) {
            // Update game state
            updateGame(currentTime);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            scoreBoard.updateScore(pipes, bird.getY());
            
            // Add a delay to control game speed
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            
            currentTime = System.currentTimeMillis();
        }
    }

    /**
     * Updates the game state including bird movement, pipe movement, and pipe generation.
     *
     * @param currentTime the current time in milliseconds
     */
    private void updateGame(long currentTime) {
        // Move the bird
        bird.move();
        
        // Move pipes
        for (int i = pipes.size() - 1; i >= 0; i--) {
            Pipe pipe = pipes.get(i);
            pipe.move();
            
            // Remove pipes that are off screen
            if (pipe.isOffScreen()) {
                pipes.remove(i);
            }
        }
        
        // Generate new pipes
        if (currentTime - lastPipeGenerationTime > PIPE_GENERATION_INTERVAL) {
            pipes.add(new Pipe(400)); // Add pipe at x=400
            lastPipeGenerationTime = currentTime;
        }
    }
}