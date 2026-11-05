/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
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
    private static final int GAME_WIDTH = 400;
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /** The interval at which pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 100;
    
    /** The current frame count for pipe generation. */
    private int frameCount;
    
    /**
     * Creates a new Game instance.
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
     */
    public void startGame() {
        // Initialize the game state
        initializeGame();
        
        // Main game loop
        while (true) {
            // Update game state
            updateGameState();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                break; // End the game if collision occurs
            }
            
            // Update score
            scoreBoard.updateScore(pipes);
            
            // Increment frame count
            frameCount++;
            
            // Generate new pipes periodically
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(GAME_WIDTH));
            }
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Simulate game delay (for demonstration purposes)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Initializes the game state.
     */
    private void initializeGame() {
        // Reset score
        scoreBoard.resetScore();
        
        // Clear pipes
        pipes.clear();
        
        // Reset bird position
        bird.setYPosition(250.0);
    }
    
    /**
     * Updates the game state.
     */
    private void updateGameState() {
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
    }
}