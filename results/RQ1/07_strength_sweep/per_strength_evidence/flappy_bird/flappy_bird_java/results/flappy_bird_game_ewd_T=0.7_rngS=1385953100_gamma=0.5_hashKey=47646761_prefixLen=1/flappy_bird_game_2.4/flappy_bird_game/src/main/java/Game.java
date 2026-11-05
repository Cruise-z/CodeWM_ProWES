/**
 * Orchestrates the Flappy Bird game.
 * Manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** The collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game running state */
    private boolean isRunning;
    
    /** The game width */
    private static final int GAME_WIDTH = 800;
    
    /** The game height */
    private static final int GAME_HEIGHT = 400;

    /**
     * Constructs a new Game instance.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(GAME_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }

    /**
     * Starts the game loop.
     * Continuously updates the game state until the game ends.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame update
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            isRunning = false;
        }
        
        // Update score (in a real implementation, this would happen when bird passes pipe)
        // For simplicity, we'll just update score here
        scoreBoard.updateScore();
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
     * Gets the pipe obstacle.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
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

    /**
     * Checks if the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}