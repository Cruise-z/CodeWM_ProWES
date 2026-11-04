/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default ground level position */
    private static final int DEFAULT_GROUND_LEVEL = 550;
    
    /** Default ceiling level position */
    private static final int DEFAULT_CEILING_LEVEL = 0;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** Ground level position */
    private int groundLevel;
    
    /** Ceiling level position */
    private int ceilingLevel;
    
    /** The bird in the game */
    private Bird bird;
    
    /** List of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if game is over */
    private boolean gameOver;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
        this.ceilingLevel = DEFAULT_CEILING_LEVEL;
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector(windowHeight, windowWidth, groundLevel, ceilingLevel);
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
        
        // Initialize with first pipe
        Pipe firstPipe = new Pipe();
        firstPipe.generate(50, windowHeight);
        pipes.add(firstPipe);
    }
    
    /**
     * Starts the game loop.
     * Continuously updates game state until game over.
     */
    public void startGame() {
        // In a real implementation, this would be a game loop
        // For now, we'll simulate a simple game cycle
        
        // Move bird
        bird.move();
        
        // Move pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipe when needed
        Pipe lastPipe = pipes.get(pipes.size() - 1);
        if (lastPipe.isOffScreen(windowWidth)) {
            Pipe newPipe = new Pipe();
            newPipe.generate(50, windowHeight);
            pipes.add(newPipe);
        }
        
        // Check for passed pipes and update score
        for (Pipe pipe : pipes) {
            if (pipe.hasPassed(bird.getXPosition())) {
                pipe.markAsPassed();
            }
        }
        scoreBoard.updateScore(pipes);
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes)) {
            gameOver = true;
        }
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current bird.
     *
     * @return the bird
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
     * Gets the collision detector.
     *
     * @return collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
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
     * Checks if the game is over.
     *
     * @return true if game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
}