/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** The width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** The interval at which pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation */
    private int frameCount;
    
    /**
     * Creates a new game instance.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
    }
    
    /**
     * Starts the game loop.
     * This method controls the game lifecycle including bird movement,
     * pipe generation and movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(GAME_WIDTH));
        
        // Main game loop
        while (true) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(GAME_WIDTH));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectGroundOrCeilingCollision(bird) || 
                collisionDetector.detectPipeCollision(bird, pipes.get(0))) {
                break; // Game over
            }
            
            // Update score when passing pipes
            // For simplicity, we assume the first pipe is the one being passed
            if (!pipes.isEmpty() && pipes.get(0).getXPosition() + pipes.get(0).getPipeWidth() < 50) {
                scoreBoard.updateScore();
            }
            
            // In a real implementation, this would control the frame rate
            try {
                Thread.sleep(20); // ~50 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}