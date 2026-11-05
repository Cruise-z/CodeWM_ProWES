/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default ground level position */
    private static final int DEFAULT_GROUND_LEVEL = 550;
    
    /** Default ceiling level position */
    private static final int DEFAULT_CEILING_LEVEL = 0;
    
    /** Default number of pipes to maintain */
    private static final int DEFAULT_PIPE_COUNT = 3;
    
    /** The bird in the game */
    private Bird bird;
    
    /** List of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing score */
    private ScoreBoard scoreBoard;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** Ground level position */
    private int groundLevel;
    
    /** Ceiling level position */
    private int ceilingLevel;
    
    /** Flag indicating if game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
        this.ceilingLevel = DEFAULT_CEILING_LEVEL;
        this.isRunning = false;
        
        // Initialize the first set of pipes
        initializePipes();
    }
    
    /**
     * Constructs a new Game with specified window dimensions.
     *
     * @param windowHeight height of the game window
     * @param windowWidth width of the game window
     * @param groundLevel ground level position
     * @param ceilingLevel ceiling level position
     */
    public Game(int windowHeight, int windowWidth, int groundLevel, int ceilingLevel) {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector(windowHeight, windowWidth, groundLevel, ceilingLevel);
        this.scoreBoard = new ScoreBoard();
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.groundLevel = groundLevel;
        this.ceilingLevel = ceilingLevel;
        this.isRunning = false;
        
        // Initialize the first set of pipes
        initializePipes();
    }
    
    /**
     * Initializes the initial set of pipes.
     */
    private void initializePipes() {
        // Create initial pipes
        for (int i = 0; i < DEFAULT_PIPE_COUNT; i++) {
            Pipe pipe = new Pipe();
            pipe.generate(50, windowHeight);
            pipes.add(pipe);
        }
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipes
            for (Pipe pipe : pipes) {
                pipe.move();
                
                // Generate new pipe when old one goes off screen
                if (pipe.isOffScreen(windowWidth)) {
                    pipe.generate(50, windowHeight);
                }
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            scoreBoard.updateScore(pipes, bird);
            
            // Small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current bird.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes.
     *
     * @return list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
    
    /**
     * Gets the score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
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
     * Checks if the game is currently running.
     *
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}