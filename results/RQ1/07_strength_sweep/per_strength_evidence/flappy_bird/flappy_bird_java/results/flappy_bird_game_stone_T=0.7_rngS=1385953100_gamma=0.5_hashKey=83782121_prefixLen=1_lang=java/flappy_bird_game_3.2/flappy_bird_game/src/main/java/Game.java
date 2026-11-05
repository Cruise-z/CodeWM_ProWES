/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the coordination between bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The list of pipes currently in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The width of the game screen. */
    private static final int SCREEN_WIDTH = 400;
    
    /** The height of the game screen. */
    private static final int SCREEN_HEIGHT = 600;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation timing. */
    private int frameCount;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
    }

    /**
     * Starts the main game loop.
     * This method controls the game flow including bird movement, pipe generation,
     * collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate(SCREEN_WIDTH));
        
        // Game loop simulation
        for (int i = 0; i < 100; i++) { // Simulate 100 frames for demonstration
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(Pipe.generate(SCREEN_WIDTH));
            }
            
            // Remove pipes that are off-screen
            pipes.removeIf(pipe -> pipe.isOffScreen(SCREEN_WIDTH));
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score (in a real game, this would happen when bird passes pipes)
            scoreBoard.updateScore(pipes);
        }
    }
}