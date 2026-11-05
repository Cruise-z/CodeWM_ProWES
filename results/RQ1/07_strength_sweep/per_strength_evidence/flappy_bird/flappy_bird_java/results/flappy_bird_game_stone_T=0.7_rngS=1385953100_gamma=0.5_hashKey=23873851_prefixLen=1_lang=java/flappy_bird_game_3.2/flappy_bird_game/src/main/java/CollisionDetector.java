/**
 * Detects collisions between the bird and pipes or ground/floor in the Flappy Bird game.
 * Implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    /** Default ground level position */
    private static final int DEFAULT_GROUND_LEVEL = 550;
    
    /** Height of the game screen */
    private final int screenHeight;
    /** Ground level position */
    private final int groundLevel;
    
    /**
     * Constructor for CollisionDetector class.
     * Initializes the collision detector with default screen dimensions.
     */
    public CollisionDetector() {
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
    }
    
    /**
     * Constructor for CollisionDetector class with custom screen dimensions.
     *
     * @param screenHeight height of the game screen
     * @param groundLevel y-position of the ground level
     */
    public CollisionDetector(int screenHeight, int groundLevel) {
        this.screenHeight = screenHeight;
        this.groundLevel = groundLevel;
    }
    
    /**
     * Detects if the bird has collided with any pipes or the ground.
     *
     * @param bird the bird object
     * @param pipes list of pipes to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getYPosition() >= groundLevel) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getYPosition() <= 0) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            if (isBirdCollidingWithPipe(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the bird is colliding with a specific pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurred, false otherwise
     */
    private boolean isBirdCollidingWithPipe(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        
        // Check if bird's x position is within the pipe's horizontal bounds
        if (birdX + 30 > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird's y position is outside the pipe's vertical gaps
            int topPipeHeight = pipe.getTopPipeHeight();
            int gap = pipe.getGap();
            int bottomPipeY = pipe.getBottomPipeYPosition();
            
            // Bird is above top pipe or below bottom pipe
            if (birdY < topPipeHeight || birdY + 30 > bottomPipeY) {
                return true;
            }
        }
        
        return false;
    }
}