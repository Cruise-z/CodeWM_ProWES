/**
 * Detects collisions between the bird and pipes or ground/cieling.
 * Implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default ground level for collision detection */
    private static final int GROUND_LEVEL = 500;
    
    /** Default ceiling level for collision detection */
    private static final int CEILING_LEVEL = 0;
    
    /** Default bird radius for collision detection */
    private static final int BIRD_RADIUS = 15;
    
    /** Default pipe width for collision detection */
    private static final int PIPE_WIDTH = 60;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird position
        double birdX = bird.getXPosition();
        double birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        double pipeX = pipe.getXPosition();
        double topPipeHeight = pipe.getTopPipeHeight();
        double bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        int gap = pipe.getGap();
        
        // Check collision with top pipe
        boolean topPipeCollision = 
            (birdX + BIRD_RADIUS > pipeX) && 
            (birdX - BIRD_RADIUS < pipeX + pipeWidth) && 
            (birdY - BIRD_RADIUS < topPipeHeight);
            
        // Check collision with bottom pipe
        boolean bottomPipeCollision = 
            (birdX + BIRD_RADIUS > pipeX) && 
            (birdX - BIRD_RADIUS < pipeX + pipeWidth) && 
            (birdY + BIRD_RADIUS > topPipeHeight + gap);
            
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Detects if the bird has collided with the ground.
     * 
     * @param bird The bird object
     * @return true if collision with ground detected, false otherwise
     */
    public boolean detectGroundCollision(Bird bird) {
        double birdY = bird.getYPosition();
        return birdY + BIRD_RADIUS > GROUND_LEVEL;
    }
    
    /**
     * Detects if the bird has collided with the ceiling.
     * 
     * @param bird The bird object
     * @return true if collision with ceiling detected, false otherwise
     */
    public boolean detectCeilingCollision(Bird bird) {
        double birdY = bird.getYPosition();
        return birdY - BIRD_RADIUS < CEILING_LEVEL;
    }
}