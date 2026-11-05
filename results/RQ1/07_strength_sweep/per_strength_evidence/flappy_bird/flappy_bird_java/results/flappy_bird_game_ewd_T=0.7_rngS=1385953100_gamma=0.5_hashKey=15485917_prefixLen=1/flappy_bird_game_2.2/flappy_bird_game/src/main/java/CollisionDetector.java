/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class contains pure rules for collision detection without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipes The list of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            if (pipe == null) {
                continue;
            }
            
            // Get pipe's bounding box coordinates
            double pipeLeft = pipe.getXPosition();
            double pipeRight = pipe.getXPosition() + pipe.getPipeWidth();
            double pipeTop = 0;
            double pipeBottom = pipe.getTopPipeHeight();
            
            // Check if bird collides with top pipe
            if (isColliding(birdLeft, birdRight, birdTop, birdBottom,
                           pipeLeft, pipeRight, pipeTop, pipeBottom)) {
                return true;
            }
            
            // Calculate bottom pipe's coordinates
            pipeTop = pipe.getTopPipeHeight() + pipe.getPipeGap();
            pipeBottom = pipeTop + pipe.getTopPipeHeight(); // This is wrong, let me correct it
            
            // Correct calculation for bottom pipe
            pipeBottom = 600; // Assuming screen height is 600
            pipeTop = pipe.getTopPipeHeight() + pipe.getPipeGap();
            
            // Check if bird collides with bottom pipe
            if (isColliding(birdLeft, birdRight, birdTop, birdBottom,
                           pipeLeft, pipeRight, pipeTop, pipeBottom)) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= 0 || bird.getYPosition() + bird.getHeight() >= 600) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check if two rectangles are colliding.
     * 
     * @param birdLeft Left edge of bird bounding box
     * @param birdRight Right edge of bird bounding box
     * @param birdTop Top edge of bird bounding box
     * @param birdBottom Bottom edge of bird bounding box
     * @param pipeLeft Left edge of pipe bounding box
     * @param pipeRight Right edge of pipe bounding box
     * @param pipeTop Top edge of pipe bounding box
     * @param pipeBottom Bottom edge of pipe bounding box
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