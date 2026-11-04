/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe or with the ground or ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground (assuming ground is at y=400)
        if (bird.getYPosition() + bird.getHeight() > 400) {
            return true;
        }
        
        // Check collision with ceiling (assuming ceiling is at y=0)
        if (bird.getYPosition() < 0) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Get bird's bounding box coordinates
            double birdLeft = 50; // Assuming bird starts at x=50
            double birdRight = birdLeft + bird.getWidth();
            double birdTop = bird.getYPosition();
            double birdBottom = birdTop + bird.getHeight();
            
            // Get pipe's bounding box coordinates
            double pipeLeft = pipe.getXPosition();
            double pipeRight = pipeLeft + Pipe.getPIPE_WIDTH();
            double pipeTop = 0;
            double pipeBottom = pipe.getTopPipeHeight();
            
            // Check collision with top pipe
            if (isColliding(birdLeft, birdRight, birdTop, birdBottom, 
                           pipeLeft, pipeRight, pipeTop, pipeBottom)) {
                return true;
            }
            
            // Calculate bottom pipe's top position
            double bottomPipeTop = pipe.getTopPipeHeight() + Pipe.getPIPE_GAP();
            double bottomPipeBottom = 400; // Assuming screen height is 400
            
            // Check collision with bottom pipe
            if (isColliding(birdLeft, birdRight, birdTop, birdBottom,
                           pipeLeft, pipeRight, bottomPipeTop, bottomPipeBottom)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to determine if two rectangles are colliding.
     * 
     * @param birdLeft left coordinate of bird rectangle
     * @param birdRight right coordinate of bird rectangle
     * @param birdTop top coordinate of bird rectangle
     * @param birdBottom bottom coordinate of bird rectangle
     * @param pipeLeft left coordinate of pipe rectangle
     * @param pipeRight right coordinate of pipe rectangle
     * @param pipeTop top coordinate of pipe rectangle
     * @param pipeBottom bottom coordinate of pipe rectangle
     * @return true if rectangles are colliding, false otherwise
     */
    private boolean isColliding(double birdLeft, double birdRight, double birdTop, double birdBottom,
                               double pipeLeft, double pipeRight, double pipeTop, double pipeBottom) {
        return birdRight > pipeLeft && 
               birdLeft < pipeRight && 
               birdBottom > pipeTop && 
               birdTop < pipeBottom;
    }
}