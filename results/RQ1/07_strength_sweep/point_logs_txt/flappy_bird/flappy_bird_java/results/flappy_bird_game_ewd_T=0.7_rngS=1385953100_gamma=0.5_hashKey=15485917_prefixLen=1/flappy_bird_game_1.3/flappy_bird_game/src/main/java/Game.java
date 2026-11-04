/**
 * Game class orchestrates the Flappy Bird game logic.
 * This class manages the game state and coordinates between different game components.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipes in the game. */
    private Pipe[] pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the score. */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes to manage. */
    private static final int MAX_PIPES = 10;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The game height. */
    private static final int GAME_HEIGHT = 500;
    
    /** The game width. */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Creates a new Game instance.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize the first pipe
        this.pipes[0] = new Pipe(INITIAL_PIPE_X);
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just demonstrate the basic orchestration
        
        // Move the bird
        bird.move();
        
        // Move the pipes
        for (Pipe pipe : pipes) {
            if (pipe != null) {
                pipe.move();
                
                // Generate new pipe when the current one moves off screen
                if (pipe.getXPosition() < -Pipe.getPipeWidth()) {
                    // Find next available slot
                    for (int i = 0; i < MAX_PIPES; i++) {
                        if (pipes[i] == null) {
                            pipes[i] = new Pipe(GAME_WIDTH);
                            break;
                        }
                    }
                }
            }
        }
        
        // Generate new pipes periodically
        generateNewPipes();
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipes);
        
        // Update score based on passed pipes
        updateScore();
        
        // Handle game over condition
        if (collision) {
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
        }
    }
    
    /**
     * Generates new pipes periodically.
     */
    private void generateNewPipes() {
        // Check if we need to generate a new pipe
        boolean shouldGenerate = true;
        for (Pipe pipe : pipes) {
            if (pipe != null && pipe.getXPosition() > GAME_WIDTH / 2) {
                shouldGenerate = false;
                break;
            }
        }
        
        if (shouldGenerate) {
            // Find next available slot
            for (int i = 0; i < MAX_PIPES; i++) {
                if (pipes[i] == null) {
                    pipes[i] = new Pipe(GAME_WIDTH);
                    break;
                }
            }
        }
    }
    
    /**
     * Updates the score based on pipes passed by the bird.
     */
    private void updateScore() {
        for (Pipe pipe : pipes) {
            if (pipe != null && !pipe.isPassedBird()) {
                // Check if bird has passed this pipe
                if (pipe.getXPosition() + Pipe.getPipeWidth() < 100) { // 100 is bird's x position
                    pipe.setPassedBird(true);
                    scoreBoard.updateScore(true);
                }
            }
        }
    }
}