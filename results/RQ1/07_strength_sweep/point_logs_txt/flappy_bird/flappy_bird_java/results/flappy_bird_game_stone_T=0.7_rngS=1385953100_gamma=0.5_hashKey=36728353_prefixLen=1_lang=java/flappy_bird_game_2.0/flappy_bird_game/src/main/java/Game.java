/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird movement, pipe generation and movement,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** The width of the game window. */
    private static final int WINDOW_WIDTH = 400;
    
    /** The height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation. */
    private int frameCount;
    
    /**
     * Constructs a new Game object and initializes game components.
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
     * This method runs the core game logic including bird movement,
     * pipe generation and movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(WINDOW_WIDTH));
        
        // Main game loop
        while (true) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(WINDOW_WIDTH));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                break; // End the game on collision
            }
            
            // Update the score
            scoreBoard.updateScore(pipes, bird);
            
            // For demonstration purposes, we'll just print the score
            // In a real implementation, this would update the UI
            System.out.println("Current Score: " + scoreBoard.getScore());
            
            // Small delay to control game speed (simulating game loop timing)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}