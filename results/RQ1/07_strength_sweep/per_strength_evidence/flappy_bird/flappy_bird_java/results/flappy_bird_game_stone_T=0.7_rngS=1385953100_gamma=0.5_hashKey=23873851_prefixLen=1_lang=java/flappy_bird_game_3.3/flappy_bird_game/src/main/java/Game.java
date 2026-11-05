/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * and checking for game over conditions.
 */
public class Game {
    /** Default game screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    /** Default game screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** The bird in the game */
    private final Bird bird;
    /** List of pipes in the game */
    private final java.util.List<Pipe> pipes;
    /** Collision detector for checking collisions */
    private final CollisionDetector collisionDetector;
    /** Score board for tracking the player's score */
    private final ScoreBoard scoreBoard;
    /** Screen width */
    private final int screenWidth;
    /** Screen height */
    private final int screenHeight;
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        this(DEFAULT_SCREEN_WIDTH, DEFAULT_SCREEN_HEIGHT);
    }
    
    /**
     * Constructor for Game class with custom screen dimensions.
     *
     * @param screenWidth width of the game screen
     * @param screenHeight height of the game screen
     */
    public Game(int screenWidth, int screenHeight) {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector(screenHeight, screenHeight - 50);
        this.scoreBoard = new ScoreBoard();
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipes.add(Pipe.generate(screenHeight));
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < screenWidth - 200) {
                pipes.add(Pipe.generate(screenHeight));
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(pipe -> pipe.isOffScreen(screenWidth));
            
            // Check for passed pipes and update score
            for (Pipe pipe : pipes) {
                if (pipe.isPassed(bird.getXPosition())) {
                    pipe.markAsPassed();
                    scoreBoard.updateScore();
                }
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
            }
            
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
     * Makes the bird flap.
     * Triggers the bird to jump upward.
     */
    public void flap() {
        bird.flap();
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
     * Gets the bird object.
     *
     * @return bird object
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
}