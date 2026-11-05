/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_HEIGHT = 600;
    
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the score */
    private ScoreBoard scoreBoard;
    
    /** Game width */
    private final int width;
    /** Game height */
    private final int height;
    
    /**
     * Constructor to initialize the game with default values.
     */
    public Game() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor to initialize the game with custom values.
     *
     * @param width Game width
     * @param height Game height
     */
    public Game(int width, int height) {
        this.width = width;
        this.height = height;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Start the game loop.
     * This method orchestrates the game flow including bird movement,
     * pipe movement and generation, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain the main game loop
        // For now, we'll just demonstrate the basic flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collision
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes the pipe
        if (pipe.hasPassed(bird.getXPosition())) {
            scoreBoard.updateScore();
        }
        
        // In a full implementation, collision would end the game
        // For now, we just print the current state
        System.out.println("Bird Position: (" + bird.getXPosition() + ", " + bird.getYPosition() + ")");
        System.out.println("Pipe Position: (" + pipe.getXPosition() + ", " + pipe.getTopPipeHeight() + ")");
        System.out.println("Score: " + scoreBoard.getScore());
    }
}