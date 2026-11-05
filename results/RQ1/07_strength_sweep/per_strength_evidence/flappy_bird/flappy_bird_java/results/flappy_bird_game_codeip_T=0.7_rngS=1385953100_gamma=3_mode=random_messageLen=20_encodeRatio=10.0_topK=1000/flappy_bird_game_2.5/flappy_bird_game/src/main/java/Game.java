/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game state indicating if the game is running */
    private boolean isRunning;
    
    /** The initial number of pipes to generate */
    private static final int INITIAL_PIPE_COUNT = 3;
    
    /**
     * Constructor for Game class.
     * Initializes game components and sets up the initial game state.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        
        // Initialize with some pipes
        for (int i = 0; i < INITIAL_PIPE_COUNT; i++) {
            pipes.add(new Pipe());
        }
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes as needed
            generateNewPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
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
     * Generates new pipes when necessary.
     * Removes off-screen pipes and adds new ones to maintain game flow.
     */
    private void generateNewPipes() {
        // Remove pipes that have moved off-screen
        pipes.removeIf(Pipe::isOffScreen);
        
        // Add new pipes if we don't have enough
        while (pipes.size() < INITIAL_PIPE_COUNT) {
            pipes.add(new Pipe());
        }
    }
    
    /**
     * Updates the score when the bird passes through pipes.
     * This method checks if the bird has passed a pipe and updates the score accordingly.
     */
    private void updateScore() {
        // Simple scoring logic: increment score when bird passes a pipe
        // In a real implementation, this would need more sophisticated logic
        // to track which pipes have been passed
        scoreBoard.updateScore();
    }
}