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
    /** Flag indicating if game is over */
    private boolean gameOver;
    
    /**
     * Constructor for Game class with default values.
     */
    public Game() {
        this(DEFAULT_GAME_WIDTH, DEFAULT_GAME_HEIGHT);
    }
    
    /**
     * Constructor for Game class with custom parameters.
     * 
     * @param gameWidth Width of the game area
     * @param gameHeight Height of the game area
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
     * Starts the Flappy Bird game.
     * This method contains the main game loop and handles game state transitions.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move bird
        bird.move();
        
        // Move pipe
        pipe.move();
        
        // Generate new pipe if needed
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            gameOver = true;
        }
        
        // Update score if bird passes pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            pipe.setPassed(true);
            scoreBoard.updateScore();
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when user interacts with the game.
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
     * Gets the flag indicating if game is over.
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
        bird.flap(); // Reset bird position
        pipe.generate(); // Reset pipe position
        scoreBoard.resetScore(); // Reset score
        gameOver = false;
    }
}