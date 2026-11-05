/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game window height */
    private static final double WINDOW_HEIGHT = 500.0;
    
    /** The game window width */
    private static final double WINDOW_WIDTH = 400.0;
    
    /** The distance between pipe generations */
    private static final double PIPE_INTERVAL = 200.0;
    
    /** The x-position where pipes start appearing */
    private static final double PIPE_START_X = WINDOW_WIDTH;
    
    /** The game state indicating if the game is running */
    private boolean isRunning;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }

    /**
     * Starts the game loop and manages the game lifecycle.
     * This method runs the core game logic including movement, pipe generation,
     * collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(PIPE_START_X));
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes
            generateNewPipes();
            
            // Remove pipes that are off-screen
            removeOffScreenPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes.get(0))) {
                isRunning = false;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates new pipes when needed based on the pipe interval.
     */
    private void generateNewPipes() {
        Pipe lastPipe = pipes.get(pipes.size() - 1);
        if (lastPipe.getX() + lastPipe.getWidth() < PIPE_INTERVAL) {
            pipes.add(new Pipe(PIPE_START_X));
        }
    }
    
    /**
     * Removes pipes that have moved off the screen.
     */
    private void removeOffScreenPipes() {
        pipes.removeIf(Pipe::isOffScreen);
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        Pipe firstPipe = pipes.get(0);
        if (firstPipe.getX() + firstPipe.getWidth() < WINDOW_WIDTH / 4) {
            scoreBoard.updateScore();
        }
    }
}