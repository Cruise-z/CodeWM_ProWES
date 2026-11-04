/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The ground level */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The game running flag */
    private boolean isRunning;
    
    /** The pipe generation interval */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count */
    private int frameCount;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.frameCount = 0;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        // Initialize the first pipe
        pipes.add(new Pipe(400));
        
        // Main game loop
        while (isRunning) {
            update();
            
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
     * Updates the game state for one frame.
     * Moves the bird, pipes, checks collisions, and updates the score.
     */
    private void update() {
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes at intervals
        frameCount++;
        if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
            pipes.add(new Pipe(400));
        }
        
        // Remove pipes that have moved off-screen
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes)) {
            isRunning = false;
            return;
        }
        
        // Update score for passed pipes
        updateScoreForPassedPipes();
    }

    /**
     * Updates the score for pipes that have been passed by the bird.
     */
    private void updateScoreForPassedPipes() {
        for (Pipe pipe : pipes) {
            // Simple check to see if the bird has passed the pipe
            // This assumes the bird's x position is checked against the pipe's x position
            if (pipe.getX() + pipe.getWidth() < 100) { // Bird x position is assumed to be around 100
                scoreBoard.updateScore();
            }
        }
    }

    /**
     * Gets the bird entity.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the list of pipes.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }

    /**
     * Gets the collision detector.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the scoreboard.
     *
     * @return the scoreboard
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}