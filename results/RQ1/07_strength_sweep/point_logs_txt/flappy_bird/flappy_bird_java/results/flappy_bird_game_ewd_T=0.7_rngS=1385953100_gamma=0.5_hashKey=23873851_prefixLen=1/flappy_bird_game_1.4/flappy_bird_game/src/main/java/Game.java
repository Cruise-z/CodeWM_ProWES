/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 600;
    
    /** The bird in the game */
    private Bird bird;
    /** The pipes in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the score */
    private ScoreBoard scoreBoard;
    /** Game width */
    private final int gameWidth;
    /** Game height */
    private final int gameHeight;
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /**
     * Constructor to initialize the game with default values.
     */
    public Game() {
        this(DEFAULT_GAME_WIDTH, DEFAULT_GAME_HEIGHT);
    }
    
    /**
     * Constructor to initialize the game with custom values.
     *
     * @param gameWidth Width of the game
     * @param gameHeight Height of the game
     */
    public Game(int gameWidth, int gameHeight) {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
    }
    
    /**
     * Start the game loop.
     * This method orchestrates the game flow including bird movement,
     * pipe movement and generation, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe = new Pipe();
        }
        
        // Check for collision
        if (collisionDetector.detectCollision(bird, pipe)) {
            gameOver = true;
        }
        
        // Check if bird has passed the pipe
        if (pipe.hasPassed(bird.getXPosition())) {
            scoreBoard.updateScore();
        }
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Check if the game is over.
     *
     * @return true if game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
    
    /**
     * Get the bird object.
     *
     * @return bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Get the pipe object.
     *
     * @return pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Get the score board object.
     *
     * @return score board object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}