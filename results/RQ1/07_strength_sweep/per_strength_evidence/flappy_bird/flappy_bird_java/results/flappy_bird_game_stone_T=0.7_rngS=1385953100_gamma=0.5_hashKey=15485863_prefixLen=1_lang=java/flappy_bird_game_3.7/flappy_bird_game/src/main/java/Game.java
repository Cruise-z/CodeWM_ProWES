/**
 * Game orchestrates the main game loop and manages all game components.
 * It handles the coordination between the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird object representing the player */
    private Bird bird;
    
    /** Array of pipes currently on screen */
    private Pipe[] pipes;
    
    /** Collision detector for checking bird-pipe collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking and updating the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is currently running */
    private boolean isRunning;
    
    /** Default screen width for reference */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default screen height for reference */
    private static final int SCREEN_HEIGHT = 600;
    
    /** The distance between pipes */
    private static final int PIPE_GAP = 150;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_INTERVAL = 150;

    /**
     * Constructs a new Game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[0];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Move pipes and generate new ones as needed
            movePipes();
            
            // Check for collisions
            if (checkCollisions()) {
                isRunning = false;
                break;
            }
            
            // Update score based on passed pipes
            updateScore();
            
            // Small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Moves all pipes and generates new ones when necessary.
     */
    private void movePipes() {
        // Move existing pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Remove off-screen pipes
        int newSize = 0;
        Pipe[] newPipes = new Pipe[pipes.length];
        for (Pipe pipe : pipes) {
            if (!pipe.isOffScreen()) {
                newPipes[newSize++] = pipe;
            }
        }
        
        // Shrink array if needed
        if (newSize < pipes.length) {
            Pipe[] temp = new Pipe[newSize];
            System.arraycopy(newPipes, 0, temp, 0, newSize);
            pipes = temp;
        }
        
        // Generate new pipes as needed
        if (pipes.length == 0 || pipes[pipes.length - 1].getXPosition() < SCREEN_WIDTH - PIPE_INTERVAL) {
            pipes = java.util.Arrays.copyOf(pipes, pipes.length + 1);
            pipes[pipes.length - 1] = new Pipe(SCREEN_WIDTH);
        }
    }

    /**
     * Checks for collisions between the bird and pipes.
     * 
     * @return true if a collision occurred, false otherwise
     */
    private boolean checkCollisions() {
        return collisionDetector.detectCollision(bird, pipes);
    }

    /**
     * Updates the score based on pipes that have been passed.
     */
    private void updateScore() {
        for (Pipe pipe : pipes) {
            if (pipe.hasPassed(bird.getYPosition())) {
                scoreBoard.updateScore(true);
            }
        }
    }

    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Gets the bird object.
     * 
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the array of pipes.
     * 
     * @return the pipes
     */
    public Pipe[] getPipes() {
        return pipes;
    }

    /**
     * Gets the score board.
     * 
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
}