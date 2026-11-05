/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and managing interactions between entities.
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
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** The initial number of pipes to generate */
    private static final int INITIAL_PIPE_COUNT = 3;
    
    /**
     * Creates a new game instance with initialized entities.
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
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move pipes and generate new ones as needed
            for (Pipe pipe : pipes) {
                pipe.move();
                
                // Generate a new pipe when the current one goes off-screen
                if (pipe.isOffScreen()) {
                    pipe.generate();
                }
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through a pipe
            // For simplicity, we assume the bird passes a pipe when it moves past the first pipe
            // In a real implementation, this would be more sophisticated
            if (!pipes.isEmpty() && bird.getYPosition() > pipes.get(0).getTopPipeHeight() && 
                bird.getYPosition() < 600 - pipes.get(0).getBottomPipeHeight()) {
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird entity.
     * 
     * @return The bird entity
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes.
     * 
     * @return The list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
}