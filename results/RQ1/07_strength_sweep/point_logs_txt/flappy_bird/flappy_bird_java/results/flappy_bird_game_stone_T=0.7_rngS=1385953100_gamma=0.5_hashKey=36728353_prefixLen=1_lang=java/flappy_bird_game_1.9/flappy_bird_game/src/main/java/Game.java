/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird movement, pipe generation and movement,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipes in the game. */
    private Pipe[] pipes;
    
    /** The collision detector for checking game over conditions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking and updating the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes to manage at once. */
    private static final int MAX_PIPES = 5;
    
    /** The initial x-position for new pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated. */
    private static final double PIPE_INTERVAL = 200.0;
    
    /** The current x-position for pipe generation. */
    private double pipeGenerationX;
    
    /**
     * Initializes the game components and sets up the initial state.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationX = INITIAL_PIPE_X;
    }
    
    /**
     * Starts the game loop.
     * This method runs the core game logic including bird movement,
     * pipe generation and movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize pipes
        for (int i = 0; i < MAX_PIPES; i++) {
            pipes[i] = new Pipe(INITIAL_PIPE_X + i * PIPE_INTERVAL);
        }
        
        // Main game loop
        while (true) {
            // Move bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes when needed
            generateNewPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score
            scoreBoard.updateScore(pipes, bird);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates new pipes when existing ones move off screen.
     */
    private void generateNewPipes() {
        // Check if we need to generate a new pipe
        if (pipes[0].getXPosition() < -pipes[0].getWidth()) {
            // Move the first pipe to the end
            Pipe firstPipe = pipes[0];
            for (int i = 0; i < MAX_PIPES - 1; i++) {
                pipes[i] = pipes[i + 1];
            }
            pipes[MAX_PIPES - 1] = new Pipe(pipeGenerationX);
            pipeGenerationX += PIPE_INTERVAL;
        }
    }
}