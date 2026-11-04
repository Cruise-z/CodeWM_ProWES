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
    
    /** The scoreboard for managing the score */
    private ScoreBoard scoreBoard;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The initial x position for pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The pipe generation interval */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current pipe generation counter */
    private int pipeGenerationCounter;
    
    /**
     * Creates a new game instance.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        // Game loop simulation
        for (int i = 0; i < 1000; i++) { // Simulate 1000 game ticks
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update the score
            scoreBoard.updateScore(pipes);
            
            // Print current game state (for demonstration purposes)
            System.out.printf("Bird Y: %.2f, Score: %d%n", bird.getYPosition(), scoreBoard.getScore());
        }
    }
}