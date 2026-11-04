/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, updating game state, and coordinating
 * between different game entities.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game screen width */
    private static final int SCREEN_WIDTH = 400;
    
    /** The game screen height */
    private static final int SCREEN_HEIGHT = 400;
    
    /** The ground level y-coordinate */
    private static final double GROUND_LEVEL = 380.0;
    
    /** The ceiling level y-coordinate */
    private static final double CEILING_LEVEL = 0.0;
    
    /** The interval between pipe generations in pixels */
    private static final double PIPE_GENERATION_INTERVAL = 200.0;
    
    /** The x-coordinate where pipes start appearing */
    private static final double PIPE_START_X = SCREEN_WIDTH;
    
    /** The last x-coordinate where a pipe was generated */
    private double lastPipeX;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.lastPipeX = PIPE_START_X;
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipes.add(Pipe.generate(SCREEN_WIDTH));
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Update pipe positions
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes as needed
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < PIPE_START_X - PIPE_GENERATION_INTERVAL) {
                pipes.add(Pipe.generate(SCREEN_WIDTH));
            }
            
            // Remove off-screen pipes
            pipes.removeIf(pipe -> pipe.isOffScreen(SCREEN_WIDTH));
            
            // Check collisions
            if (collisionDetector.checkGroundCollision(bird, GROUND_LEVEL) ||
                collisionDetector.checkCeilingCollision(bird, CEILING_LEVEL) ||
                collisionDetector.checkPipeCollision(bird, getClosestPipe())) {
                isRunning = false;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // Simulate frame delay (for demonstration purposes)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Gets the closest pipe to the bird.
     * 
     * @return the closest pipe to the bird
     */
    private Pipe getClosestPipe() {
        Pipe closestPipe = null;
        double minDistance = Double.MAX_VALUE;
        
        for (Pipe pipe : pipes) {
            double distance = pipe.getX() - bird.getX();
            if (distance > 0 && distance < minDistance) {
                minDistance = distance;
                closestPipe = pipe;
            }
        }
        
        return closestPipe;
    }
    
    /**
     * Updates the score based on passed pipes.
     */
    private void updateScore() {
        Pipe closestPipe = getClosestPipe();
        if (closestPipe != null && collisionDetector.checkPassPipe(bird, closestPipe)) {
            scoreBoard.updateScore(1);
        }
    }
    
    /**
     * Gets the current bird in the game.
     * 
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes in the game.
     * 
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
    
    /**
     * Gets the collision detector for the game.
     * 
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the scoreboard for the game.
     * 
     * @return the scoreboard
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}