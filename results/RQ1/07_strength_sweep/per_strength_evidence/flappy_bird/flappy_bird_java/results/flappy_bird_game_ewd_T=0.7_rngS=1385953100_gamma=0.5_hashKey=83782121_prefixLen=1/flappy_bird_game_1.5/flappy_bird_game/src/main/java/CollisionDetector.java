/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 50;  // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopHeight();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                  birdLeft < pipeRight && 
                                  birdBottom > pipeTop && 
                                  birdTop < pipeBottom;
        
        // Calculate bottom pipe's top position (based on gap)
        double bottomPipeTop = pipe.getTopHeight() + pipe.getGap();
        double bottomPipeBottom = bottomPipeTop + pipe.getHeight();  // Assuming pipe height is same as top
        
        // Get bottom pipe's bounding box coordinates
        double bottomPipeLeft = pipe.getX();
        double bottomPipeRight = pipe.getX() + pipe.getWidth();
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                     birdLeft < bottomPipeRight && 
                                     birdBottom > bottomPipeTop && 
                                     birdTop < bottomPipeBottom;
        
        return topPipeCollision || bottomPipeCollision;
    }
}