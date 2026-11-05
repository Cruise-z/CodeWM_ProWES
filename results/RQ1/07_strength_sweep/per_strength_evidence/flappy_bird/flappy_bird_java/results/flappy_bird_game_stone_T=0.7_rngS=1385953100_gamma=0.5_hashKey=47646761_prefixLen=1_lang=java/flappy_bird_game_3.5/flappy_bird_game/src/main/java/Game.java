/**
 * Game orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Default screen height for boundary checking */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** Default screen width for boundary checking */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_SCREEN_HEIGHT, DEFAULT_SCREEN_WIDTH);
    }
    
    /**
     * Constructs a new Game with specified screen dimensions.
     *
     * @param screenHeight Height of the game screen
     * @param screenWidth Width of the game screen
     */
    public Game(int screenHeight, int screenWidth) {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector(screenHeight, screenWidth);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Generate initial pipes
        generatePipe();
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes occasionally
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < 200) {
                generatePipe();
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipes
            for (Pipe pipe : pipes) {
                if (pipe.checkPassed(bird.getXPosition())) {
                    scoreBoard.updateScore();
                }
            }
            
            // Small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates a new pipe.
     */
    private void generatePipe() {
        Pipe newPipe = new Pipe();
        pipes.add(newPipe);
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
     * Gets the bird entity.
     *
     * @return bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes.
     *
     * @return pipes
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
}