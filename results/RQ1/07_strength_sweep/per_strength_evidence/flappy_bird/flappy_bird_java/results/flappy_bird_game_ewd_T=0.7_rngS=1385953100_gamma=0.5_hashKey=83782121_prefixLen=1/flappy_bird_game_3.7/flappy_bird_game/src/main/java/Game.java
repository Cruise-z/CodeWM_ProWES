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
     * This method initializes the game state and begins the update cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize with first pipe
        pipes.add(new Pipe(400));
        
        // Main game loop
        while (isRunning) {
            update();
            
            // Control game speed
            try {
                Thread.sleep(20); // Approximately 50 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the game state by moving game objects and checking conditions.
     */
    private void update() {
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes
        pipeGenerationCounter++;
        if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
            pipes.add(new Pipe(400));
            pipeGenerationCounter = 0;
        }
        
        // Remove pipes that have moved off screen
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        checkCollisions();
        
        // Update score
        updateScore();
    }

    /**
     * Checks for collisions between the bird and pipes or boundaries.
     */
    private void checkCollisions() {
        // Check boundary collisions
        if (collisionDetector.detectBoundaryCollision(bird)) {
            isRunning = false;
            return;
        }
        
        // Check pipe collisions
        for (Pipe pipe : pipes) {
            if (collisionDetector.detectPipeCollision(bird, pipe)) {
                isRunning = false;
                return;
            }
        }
    }

    /**
     * Updates the score when the bird passes through pipes.
     */
    private void updateScore() {
        // Simple scoring logic: give points when bird passes a pipe
        // For simplicity, we'll assume the bird always passes the first pipe
        // In a more complex implementation, this would need to track which pipes have been passed
        if (!pipes.isEmpty()) {
            Pipe firstPipe = pipes.get(0);
            if (firstPipe.getX() + firstPipe.getWidth() < 50) { // Bird passed the pipe
                scoreBoard.updateScore();
            }
        }
    }
}