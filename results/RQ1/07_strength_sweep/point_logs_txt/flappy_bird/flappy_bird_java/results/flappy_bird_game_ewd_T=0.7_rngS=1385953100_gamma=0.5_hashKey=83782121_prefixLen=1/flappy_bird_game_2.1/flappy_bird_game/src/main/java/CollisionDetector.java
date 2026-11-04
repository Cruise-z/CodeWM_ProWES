/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird collides with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 0; // Assuming bird is always at x=0 for simplicity
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomY = pipeTopHeight + pipe.getGap();
        double pipeBottomHeight = 400 - pipeBottomY; // Assuming screen height is 400
        
        // Check if bird's bounding box intersects with pipe's top or bottom parts
        boolean topPipeCollision = (birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > pipeTopHeight && 
                                   birdTop < pipeTopHeight);
        
        boolean bottomPipeCollision = (birdRight > pipeLeft && 
                                       birdLeft < pipeRight && 
                                       birdBottom > pipeBottomY && 
                                       birdTop < pipeBottomY + pipeBottomHeight);
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Detects if the bird collides with the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if collision with ground or ceiling occurs, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        // Assuming screen height is 400 pixels
        final int GROUND_LEVEL = 400;
        final int CEILING_LEVEL = 0;
        
        return bird.getY() <= CEILING_LEVEL || bird.getY() + bird.getHeight() >= GROUND_LEVEL;
    }
}