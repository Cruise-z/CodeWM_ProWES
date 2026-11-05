/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /** Default bird radius for collision detection */
    private static final int DEFAULT_BIRD_RADIUS = 20;
    
    /** Default pipe width for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 80;
    
    /** Default gap size for collision detection */
    private static final int DEFAULT_GAP_SIZE = 200;
    
    /** Bird radius for collision detection */
    private final int birdRadius;
    
    /** Pipe width for collision detection */
    private final int pipeWidth;
    
    /** Gap size for collision detection */
    private final int gapSize;
    
    /**
     * Constructs a new CollisionDetector with default properties.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_RADIUS, DEFAULT_PIPE_WIDTH, DEFAULT_GAP_SIZE);
    }
    
    /**
     * Constructs a new CollisionDetector with specified properties.
     *
     * @param birdRadius Radius of the bird for collision detection
     * @param pipeWidth Width of the pipe for collision detection
     * @param gapSize Gap size between pipes for collision detection
     */
    public CollisionDetector(int birdRadius, int pipeWidth, int gapSize) {
        this.birdRadius = birdRadius;
        this.pipeWidth = pipeWidth;
        this.gapSize = gapSize;
    }
    
    /**
     * Detects if the bird collides with the pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + birdRadius > pipeX && birdX - birdRadius < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY - birdRadius < topPipeHeight) {
                return true;
            }
            // Check if bird collides with bottom pipe
            if (birdY + birdRadius > 600 - bottomPipeHeight) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Detects if the bird hits the ground or ceiling.
     * 
     * @param bird The bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        int birdY = bird.getYPosition();
        // Bird hits the ground (y=600) or ceiling (y=0)
        return birdY - birdRadius < 0 || birdY + birdRadius > 600;
    }
}