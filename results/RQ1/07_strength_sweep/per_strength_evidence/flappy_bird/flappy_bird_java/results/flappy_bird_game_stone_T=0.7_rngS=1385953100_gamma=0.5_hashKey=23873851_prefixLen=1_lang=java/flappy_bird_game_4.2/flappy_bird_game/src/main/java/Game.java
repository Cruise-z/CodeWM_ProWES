/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    /** Default screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** The bird in the game */
    private final Bird bird;
    /** The pipes in the game */
    private final java.util.List<Pipe> pipes;
    /** Collision detector for game logic */
    private final CollisionDetector collisionDetector;
    /** Score board for tracking points */
    private final ScoreBoard scoreBoard;
    /** Screen width for boundary calculations */
    private final int screenWidth;
    /** Screen height for boundary calculations */
    private final int screenHeight;
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class.
     * Initializes all game components with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game processing.
     */
    public void startGame() {
        isRunning = true;
        
        // Generate the first pipe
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
            
            // Check for collisions
            if (collisionDetector.detectGroundCollision(bird) || 
                collisionDetector.detectCeilingCollision(bird)) {
                isRunning = false;
                break;
            }
            
            // Check pipe collisions
            for (Pipe pipe : pipes) {
                if (collisionDetector.detectPipeCollision(bird, pipe)) {
                    isRunning = false;
                    break;
                }
                
                // Update score when bird passes a pipe
                if (pipe.hasPassed(bird.getXPosition())) {
                    pipe.markAsPassed();
                    scoreBoard.updateScore();
                }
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
    
    /**
     * Gets the score board.
     *
     * @return score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
    
    /**
     * Gets the collision detector.
     *
     * @return collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
}