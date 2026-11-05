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
    
    /** Default gap size between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default pipe speed */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default pipe width */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** Ground level position */
    private int groundLevel;
    
    /** Ceiling level position */
    private int ceilingLevel;
    
    /** Gap size between pipes */
    private int gapSize;
    
    /** Pipe speed */
    private int pipeSpeed;
    
    /** Pipe width */
    private int pipeWidth;
    
    /** The bird in the game */
    private Bird bird;
    
    /** List of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
        this.ceilingLevel = DEFAULT_CEILING_LEVEL;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector(windowHeight, windowWidth, groundLevel, ceilingLevel);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        Pipe firstPipe = new Pipe();
        firstPipe.generate(pipeWidth, windowHeight);
        pipes.add(firstPipe);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipe periodically
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < 200) {
                Pipe newPipe = new Pipe();
                newPipe.generate(pipeWidth, windowHeight);
                pipes.add(newPipe);
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(pipe -> pipe.isOffScreen(windowWidth));
            
            // Check if bird passed any pipes and update score
            for (Pipe pipe : pipes) {
                if (pipe.hasPassed(bird.getXPosition())) {
                    scoreBoard.updateScore();
                    pipe.markAsPassed();
                }
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
            }
            
            // Small delay to control game speed (simulated)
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
     * This method is called when the player triggers the jump action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current bird object.
     *
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes in the game.
     *
     * @return list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
    
    /**
     * Gets the current score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}