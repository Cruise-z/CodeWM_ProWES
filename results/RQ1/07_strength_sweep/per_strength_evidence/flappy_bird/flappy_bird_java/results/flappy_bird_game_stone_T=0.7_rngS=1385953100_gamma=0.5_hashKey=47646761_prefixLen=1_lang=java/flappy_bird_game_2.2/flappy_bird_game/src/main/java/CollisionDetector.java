/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Height of the game window */
    private final int windowHeight;
    
    /** Width of the game window */
    private final int windowWidth;
    
    /**
     * Constructor for CollisionDetector class with default window size.
     */
    public CollisionDetector() {
        this(DEFAULT_WINDOW_HEIGHT, DEFAULT_WINDOW_WIDTH);
    }
    
    /**
     * Constructor for CollisionDetector class with custom window size.
     *
     * @param windowHeight Height of the game window
     * @param windowWidth Width of the game window
     */
    public CollisionDetector(int windowHeight, int windowWidth) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
    }
    
    /**
     * Detects if the bird has collided with the ground or ceiling.
     *
     * @param birdYPosition Y position of the bird
     * @return true if bird has collided with ground or ceiling, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(int birdYPosition) {
        // Check if bird hits the ground or ceiling
        return birdYPosition <= 0 || birdYPosition >= windowHeight;
    }
    
    /**
     * Detects if the bird has collided with a pipe.
     *
     * @param birdXPosition X position of the bird
     * @param birdYPosition Y position of the bird
     * @param birdRadius Radius of the bird
     * @param pipeXPosition X position of the pipe
     * @param pipeWidth Width of the pipe
     * @param topPipeHeight Height of the top pipe
     * @param gapSize Size of the gap between pipes
     * @return true if bird has collided with pipe, false otherwise
     */
    public boolean detectPipeCollision(
            int birdXPosition, 
            int birdYPosition, 
            int birdRadius,
            int pipeXPosition, 
            int pipeWidth, 
            int topPipeHeight, 
            int gapSize) {
        
        // Calculate pipe boundaries
        int pipeRight = pipeXPosition + pipeWidth;
        int pipeTopBottom = topPipeHeight;
        int pipeBottomTop = topPipeHeight + gapSize;
        
        // Check if bird is within pipe horizontal bounds
        if (birdXPosition + birdRadius > pipeXPosition && birdXPosition - birdRadius < pipeRight) {
            // Check if bird collides with top pipe
            if (birdYPosition - birdRadius < pipeTopBottom) {
                return true;
            }
            // Check if bird collides with bottom pipe
            if (birdYPosition + birdRadius > pipeBottomTop) {
                return true;
            }
        }
        
        return false;
    }
}