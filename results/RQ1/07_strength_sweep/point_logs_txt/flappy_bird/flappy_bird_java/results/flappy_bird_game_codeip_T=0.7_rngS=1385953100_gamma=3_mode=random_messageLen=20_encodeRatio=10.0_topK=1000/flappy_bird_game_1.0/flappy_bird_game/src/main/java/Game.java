/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 400;
    
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Constructor for Game class.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }
    
    /**
     * Starts the game loop.
     * This method runs the main game logic including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame update
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one has moved off screen
        if (pipe.getX() + pipe.getWidth() < 0) {
            pipe.generate();
        }
        
        // Check for collision
        if (collisionDetector.detectCollision(bird, pipe)) {
            isRunning = false;
        }
        
        // Update score if bird passes the pipe
        if (!pipe.isPassed() && bird.getX() > pipe.getX() + pipe.getWidth()) {
            pipe.setPassed();
            scoreBoard.updateScore();
        }
    }
    
    /**
     * Gets the current bird in the game.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the current pipe in the game.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Gets the current score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
    
    /**
     * Gets the running status of the game.
     *
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}