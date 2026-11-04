/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game running state */
    private boolean isRunning;
    
    /** The gap between pipe generations */
    private static final int PIPE_GENERATION_GAP = 200;
    
    /** The current distance traveled for pipe generation */
    private int distanceTraveled;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.distanceTraveled = 0;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Generate initial pipes
        pipes.add(new Pipe(600));
        pipes.add(new Pipe(600 + PIPE_GENERATION_GAP));
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes
            if (pipes.size() > 0 && pipes.get(pipes.size() - 1).getX() < 600 - PIPE_GENERATION_GAP) {
                pipes.add(new Pipe(600));
            }
            
            // Remove pipes that are off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes.get(0))) {
                isRunning = false;
            }
            
            // Update score (for demonstration purposes, we'll increment score
            // when passing through a pipe - actual implementation may vary)
            // In a real implementation, this would depend on whether the bird
            // successfully passed a pipe
            // For now, we'll just simulate the score update mechanism
            if (distanceTraveled % 100 == 0) {
                scoreBoard.updateScore();
            }
            distanceTraveled++;
            
            // Add a small delay to control game speed (in a real implementation,
            // this might use a proper game loop timing mechanism)
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}