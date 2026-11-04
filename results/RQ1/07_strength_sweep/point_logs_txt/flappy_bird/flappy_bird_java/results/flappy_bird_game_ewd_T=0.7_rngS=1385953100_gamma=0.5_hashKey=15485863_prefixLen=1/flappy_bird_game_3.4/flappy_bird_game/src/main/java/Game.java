/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default height of the game screen */
    private static final int DEFAULT_SCREEN_HEIGHT = 500;
    
    /** Default width of the game screen */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Default minimum pipe height */
    private static final int DEFAULT_MIN_PIPE_HEIGHT = 50;
    
    /** Default maximum pipe height */
    private static final int DEFAULT_MAX_PIPE_HEIGHT = 300;
    
    /** Default interval between pipe generations */
    private static final int DEFAULT_PIPE_GENERATION_INTERVAL = 150;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
    /** Height of the game screen */
    private int screenHeight;
    
    /** Width of the game screen */
    private int screenWidth;
    
    /** Minimum allowed pipe height */
    private int minPipeHeight;
    
    /** Maximum allowed pipe height */
    private int maxPipeHeight;
    
    /** Interval between pipe generations */
    private int pipeGenerationInterval;
    
    /** Counter for pipe generation */
    private int pipeGenerationCounter;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.minPipeHeight = DEFAULT_MIN_PIPE_HEIGHT;
        this.maxPipeHeight = DEFAULT_MAX_PIPE_HEIGHT;
        this.pipeGenerationInterval = DEFAULT_PIPE_GENERATION_INTERVAL;
        this.pipeGenerationCounter = 0;
        
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and runs the main game loop.
     */
    public void startGame() {
        // Initialize the first pipe
        pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
        
        // Main game loop
        while (true) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= pipeGenerationInterval) {
                pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
                pipeGenerationCounter = 0;
            }
            
            // Check if bird has passed the pipe
            if (pipe.hasPassedBird(bird.getXPosition())) {
                scoreBoard.updateScore();
                pipe.markAsPassed();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, screenHeight)) {
                // Handle game over - in a real implementation, this would end the game
                break;
            }
            
            // Check if pipe is off screen
            if (pipe.isOffScreen()) {
                // In a real implementation, we might want to remove the pipe
                // and generate a new one
                // For simplicity in this implementation, we'll just let it continue
            }
            
            // Break condition for demonstration purposes
            // In a real game, this would be replaced with proper game over logic
            if (bird.getYPosition() > screenHeight || bird.getYPosition() < 0) {
                break;
            }
        }
    }
}