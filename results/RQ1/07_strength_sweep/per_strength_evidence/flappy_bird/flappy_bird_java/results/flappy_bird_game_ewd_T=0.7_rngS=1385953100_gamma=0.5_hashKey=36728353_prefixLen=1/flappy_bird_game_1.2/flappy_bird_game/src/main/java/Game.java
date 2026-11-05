/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 500;
    
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    /** Game width */
    private final int gameWidth;
    /** Game height */
    private final int gameHeight;
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_GAME_WIDTH, DEFAULT_GAME_HEIGHT);
    }
    
    /**
     * Constructs a new Game with specified dimensions.
     *
     * @param gameWidth width of the game area
     * @param gameHeight height of the game area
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
     * Starts the game loop.
     * This method controls the game flow, including moving the bird,
     * moving the pipe, checking for collisions, and updating the score.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one has moved off screen
        if (pipe.getXPosition() + pipe.getWidth() < 0) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            gameOver = true;
        }
        
        // Update score if bird passes the pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            pipe.setPassed(true);
            scoreBoard.updateScore();
        }
    }
    
    /**
     * Makes the bird flap.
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
     * Checks if the game is over.
     *
     * @return true if game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
    
    /**
     * Resets the game to its initial state.
     */
    public void resetGame() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.scoreBoard.resetScore();
        this.gameOver = false;
    }
}