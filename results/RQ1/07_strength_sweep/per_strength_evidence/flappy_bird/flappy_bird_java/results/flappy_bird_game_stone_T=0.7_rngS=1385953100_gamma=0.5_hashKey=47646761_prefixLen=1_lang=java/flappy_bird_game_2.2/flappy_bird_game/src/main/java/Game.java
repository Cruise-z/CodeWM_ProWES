/**
 * Game orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting game collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Game window height */
    private final int windowHeight;
    
    /** Game window width */
    private final int windowWidth;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /**
     * Constructor for Game class with default window size.
     */
    public Game() {
        this(DEFAULT_WINDOW_HEIGHT, DEFAULT_WINDOW_WIDTH);
    }
    
    /**
     * Constructor for Game class with custom window size.
     *
     * @param windowHeight Height of the game window
     * @param windowWidth Width of the game window
     */
    public Game(int windowHeight, int windowWidth) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector(windowHeight, windowWidth);
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
    }
    
    /**
     * Starts the game loop.
     * This method orchestrates the game flow including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame of gameplay
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen(windowWidth)) {
            pipe = new Pipe();
        }
        
        // Check if bird has passed the pipe
        if (pipe.checkIfBirdPassed(bird.getXPosition())) {
            scoreBoard.updateScore();
        }
        
        // Detect collisions
        boolean groundOrCeilingCollision = collisionDetector.detectGroundOrCeilingCollision(bird.getYPosition());
        boolean pipeCollision = collisionDetector.detectPipeCollision(
            bird.getXPosition(),
            bird.getYPosition(),
            10, // Assuming bird radius is 10
            pipe.getXPosition(),
            pipe.getPipeWidth(),
            pipe.getTopPipeHeight(),
            pipe.getGapSize()
        );
        
        // Check if game is over
        if (groundOrCeilingCollision || pipeCollision) {
            gameOver = true;
        }
    }
    
    /**
     * Makes the bird flap.
     * This method is called when the player triggers the flap action.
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