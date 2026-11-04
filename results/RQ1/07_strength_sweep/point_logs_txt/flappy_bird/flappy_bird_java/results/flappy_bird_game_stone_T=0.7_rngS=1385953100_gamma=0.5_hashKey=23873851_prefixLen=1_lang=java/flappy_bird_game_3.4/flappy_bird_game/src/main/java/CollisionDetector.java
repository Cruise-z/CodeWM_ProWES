/**
 * Detects collisions between the bird and pipes or ground/floor in the Flappy Bird game.
 * Implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default ground level (y position) where bird hits the ground */
    private static final int DEFAULT_GROUND_LEVEL = 600;
    
    /** Ground level for collision detection */
    private final int groundLevel;
    
    /**
     * Constructor for CollisionDetector class.
     * Initializes the detector with default ground level.
     */
    public CollisionDetector() {
        this.groundLevel = DEFAULT_GROUND_LEVEL;
    }
    
    /**
     * Constructor for CollisionDetector class with custom ground level.
     *
     * @param groundLevel y position of the ground
     */
    public CollisionDetector(int groundLevel) {
        this.groundLevel = groundLevel;
    }
    
    /**
     * Detects if the bird has collided with any pipe.
     * Checks both top and bottom pipes for collision.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int gap = pipe.getGap();
        int bottomPipeY = pipe.getBottomPipeYPosition();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within the horizontal bounds of the pipe
        if (birdX + 30 > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            // Check if bird collides with bottom pipe
            if (birdY + 30 > bottomPipeY) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Detects if the bird has collided with the ground.
     *
     * @param bird the bird object
     * @return true if collision with ground detected, false otherwise
     */
    public boolean detectGroundCollision(Bird bird) {
        int birdY = bird.getYPosition();
        return birdY + 30 > groundLevel;
    }
    
    /**
     * Detects if the bird has collided with the ceiling (top of screen).
     *
     * @param bird the bird object
     * @return true if collision with ceiling detected, false otherwise
     */
    public boolean detectCeilingCollision(Bird bird) {
        int birdY = bird.getYPosition();
        return birdY < 0;
    }
}