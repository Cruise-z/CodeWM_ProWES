/**
 * Game orchestrates the main game loop and manages the state of the Flappy Bird game.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird object representing the player character. */
    private Bird bird;
    
    /** The pipe object representing obstacles in the game. */
    private Pipe pipe;
    
    /** The collision detector responsible for detecting collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running. */
    private boolean isRunning;
    
    /** The initial x-position for the pipe. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for tracking pipe generation. */
    private int pipeGenerationCounter;
    
    /**
     * Constructs a new Game instance and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Move pipe
            pipe.move();
            
            // Generate new pipe periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipe = new Pipe(INITIAL_PIPE_X);
                pipeGenerationCounter = 0;
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision()) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            scoreBoard.updateScore(pipe);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
}