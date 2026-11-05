/**
 * Game orchestrates the main game loop and manages the game state.
 * This class coordinates between the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game running status */
    private boolean isRunning;
    
    /** The gap between pipe generations */
    private static final int PIPE_GAP = 200;
    
    /** The initial x-position for the first pipe */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /**
     * Creates a new game instance.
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
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < INITIAL_PIPE_X - PIPE_GAP) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
            }
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectGroundOrCeilingCollision(bird) || 
                pipes.stream().anyMatch(pipe -> collisionDetector.detectPipeCollision(bird, pipe))) {
                isRunning = false;
            }
            
            // Update score
            for (Pipe pipe : pipes) {
                scoreBoard.updateScore(pipe);
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current y-position.
     *
     * @return the bird's y-position
     */
    public double getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the list of pipes.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
}