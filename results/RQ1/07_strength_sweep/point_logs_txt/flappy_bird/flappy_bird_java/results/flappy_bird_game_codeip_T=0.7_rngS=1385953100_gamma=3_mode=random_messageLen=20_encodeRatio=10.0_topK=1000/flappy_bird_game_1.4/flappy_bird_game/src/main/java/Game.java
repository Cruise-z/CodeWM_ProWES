/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entities in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default width of the game window */
    private static final int WINDOW_WIDTH = 400;
    
    /** Default height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Default interval for generating new pipes */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for pipe generation */
    private int pipeGenerationCounter;
    
    /**
     * Constructor for Game class.
     * Initializes game components and sets up the game state.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(WINDOW_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * This method runs the core game logic including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe at intervals
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipe = new Pipe(WINDOW_WIDTH);
                pipeGenerationCounter = 0;
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            if (!pipe.isPassed() && bird.getX() > pipe.getX() + Pipe.PIPE_WIDTH) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
            
            // Check if pipe is off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(WINDOW_WIDTH);
            }
            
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
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird entity.
     *
     * @return bird entity
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe entity.
     *
     * @return pipe entity
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Makes the bird flap.
     * This simulates the bird taking off or flapping its wings.
     */
    public void flap() {
        bird.flap();
    }
}