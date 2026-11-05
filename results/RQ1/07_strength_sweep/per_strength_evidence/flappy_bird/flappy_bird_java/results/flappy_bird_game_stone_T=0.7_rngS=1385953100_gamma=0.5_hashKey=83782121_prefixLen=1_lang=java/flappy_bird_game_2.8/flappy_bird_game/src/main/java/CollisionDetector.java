/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe or with the ground or ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground (assuming screen height is 400)
        if (bird.getY() + bird.getHeight() > 400) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getY() < 0) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            // Get bird's bounding box
            int birdLeft = 100; // Assuming fixed x position for bird
            int birdRight = birdLeft + bird.getWidth();
            int birdTop = (int) bird.getY();
            int birdBottom = birdTop + bird.getHeight();
            
            // Get pipe's bounding boxes
            int pipeLeft = (int) pipe.getX();
            int pipeRight = pipeLeft + pipe.getWidth();
            int pipeTop = 0;
            int pipeBottom = (int) pipe.getTopHeight();
            
            // Check collision with top pipe
            if (isColliding(birdLeft, birdTop, birdRight, birdBottom, pipeLeft, pipeTop, pipeRight, pipeBottom)) {
                return true;
            }
            
            // Calculate bottom pipe's coordinates
            int bottomPipeTop = (int) pipe.getBottomY();
            int bottomPipeBottom = bottomPipeTop + (int) pipe.getBottomHeight();
            
            // Check collision with bottom pipe
            if (isColliding(birdLeft, birdTop, birdRight, birdBottom, pipeLeft, bottomPipeTop, pipeRight, bottomPipeBottom)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to determine if two rectangles are colliding.
     * 
     * @param birdLeft left coordinate of bird rectangle
     * @param birdTop top coordinate of bird rectangle
     * @param birdRight right coordinate of bird rectangle
     * @param birdBottom bottom coordinate of bird rectangle
     * @param pipeLeft left coordinate of pipe rectangle
     * @param pipeTop top coordinate of pipe rectangle
     * @param pipeRight right coordinate of pipe rectangle
     * @param pipeBottom bottom coordinate of pipe rectangle
     * @return true if rectangles collide, false otherwise
     */
    private boolean isColliding(int birdLeft, int birdTop, int birdRight, int birdBottom,
                               int pipeLeft, int pipeTop, int pipeRight, int pipeBottom) {
        return birdLeft < pipeRight && 
               birdRight > pipeLeft && 
               birdTop < pipeBottom && 
               birdBottom > pipeTop;
    }
}