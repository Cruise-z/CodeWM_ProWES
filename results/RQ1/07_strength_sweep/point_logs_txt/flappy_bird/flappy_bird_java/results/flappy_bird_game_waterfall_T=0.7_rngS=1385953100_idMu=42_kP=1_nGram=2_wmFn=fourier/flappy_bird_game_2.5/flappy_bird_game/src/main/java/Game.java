/**
 * Game class orchestrates the main game loop and manages the state of the Flappy Bird game.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipes in the game */
    private Pipe[] pipes;
    
    /** The collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Default number of pipes to manage */
    private static final int DEFAULT_PIPE_COUNT = 3;
    
    /** Indicates if the game is currently running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[DEFAULT_PIPE_COUNT];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        
        // Initialize pipes
        for (int i = 0; i < DEFAULT_PIPE_COUNT; i++) {
            this.pipes[i] = new Pipe();
        }
    }
    
    /**
     * Starts the game loop.
     * This method runs the main game logic including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipes
            for (Pipe pipe : pipes) {
                pipe.move();
                
                // Generate new pipe if current one is off screen
                if (pipe.isOffScreen()) {
                    pipe.generate();
                }
            }
            
            // Update score
            scoreBoard.updateScore(pipes, bird);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                // Game over logic would go here
                this.isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}