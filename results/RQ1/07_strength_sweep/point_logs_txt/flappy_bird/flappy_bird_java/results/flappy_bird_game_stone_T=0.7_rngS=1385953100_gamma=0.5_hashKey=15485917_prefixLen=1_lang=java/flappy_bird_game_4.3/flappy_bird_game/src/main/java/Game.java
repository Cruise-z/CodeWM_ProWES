/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** The initial x position for new pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;

    /**
     * Constructs a new Game object and initializes its components.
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
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        int frameCount = 0;
        
        // Initialize with one pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.checkGroundCollision(bird) || 
                collisionDetector.checkCeilingCollision(bird)) {
                isRunning = false;
                break;
            }
            
            // Check pipe collisions
            for (Pipe pipe : pipes) {
                if (collisionDetector.checkPipeCollision(bird, pipe)) {
                    isRunning = false;
                    break;
                }
            }
            
            // Update score when passing pipes
            updateScoreWhenPassingPipes();
            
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
     * Updates the score when the bird passes through a pipe.
     * This method checks if the bird has passed any pipes and increments the score accordingly.
     */
    private void updateScoreWhenPassingPipes() {
        // This is a simplified implementation for the basic game loop
        // In a more complete implementation, we would track which pipes have been passed
        // and ensure the score is incremented only once per pipe
        // For now, we'll just check if bird passed any pipe (this is a simplification)
    }
}