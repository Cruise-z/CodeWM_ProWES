/**
 * Game class orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 600;
    
    /** Bird instance */
    private final Bird bird;
    /** Pipe instance */
    private final Pipe pipe;
    /** Collision detector instance */
    private final CollisionDetector collisionDetector;
    /** Score board instance */
    private final ScoreBoard scoreBoard;
    
    /** Game width */
    private final int gameWidth;
    /** Game height */
    private final int gameHeight;
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class with default values.
     */
    public Game() {
        this(DEFAULT_GAME_WIDTH, DEFAULT_GAME_HEIGHT);
    }
    
    /**
     * Constructor for Game class with custom parameters.
     * 
     * @param gameWidth Width of the game window
     * @param gameHeight Height of the game window
     */
    public Game(int gameWidth, int gameHeight) {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the Flappy Bird game.
     * This method initializes the game state and begins the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe if current pipe is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
                scoreBoard.updateScore();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
            }
            
            // Add a small delay to control game speed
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
     * This method is called when the player interacts with the game.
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
     * Gets the bird instance.
     * 
     * @return Bird instance
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe instance.
     * 
     * @return Pipe instance
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Gets the collision detector instance.
     * 
     * @return CollisionDetector instance
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the score board instance.
     * 
     * @return ScoreBoard instance
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}