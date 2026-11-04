/**
 * Game orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** The bird entity in the game */
    private final Bird bird;
    
    /** The pipe obstacles in the game */
    private final Pipe pipe;
    
    /** Collision detector for game objects */
    private final CollisionDetector collisionDetector;
    
    /** Score board for tracking player's score */
    private final ScoreBoard scoreBoard;
    
    /** Height of the game window */
    private final int windowHeight;
    
    /** Width of the game window */
    private final int windowWidth;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_WINDOW_HEIGHT, DEFAULT_WINDOW_WIDTH);
    }
    
    /**
     * Constructs a new Game with specified window dimensions.
     *
     * @param windowHeight Height of the game window
     * @param windowWidth Width of the game window
     */
    public Game(int windowHeight, int windowWidth) {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector(windowHeight, windowWidth);
        this.scoreBoard = new ScoreBoard();
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.gameOver = false;
    }
    
    /**
     * Starts the game loop.
     * This method orchestrates the game flow including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe) || 
            collisionDetector.detectBoundaryCollision(bird)) {
            gameOver = true;
        }
        
        // Update score if bird passes the pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
            pipe.markAsPassed();
            scoreBoard.updateScore();
        }
    }
    
    /**
     * Makes the bird flap (jump).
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
     * Checks if the game is over.
     *
     * @return true if game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
    
    /**
     * Gets the bird entity.
     *
     * @return bird entity
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe obstacle.
     *
     * @return pipe obstacle
     */
    public Pipe getPipe() {
        return pipe;
    }
}