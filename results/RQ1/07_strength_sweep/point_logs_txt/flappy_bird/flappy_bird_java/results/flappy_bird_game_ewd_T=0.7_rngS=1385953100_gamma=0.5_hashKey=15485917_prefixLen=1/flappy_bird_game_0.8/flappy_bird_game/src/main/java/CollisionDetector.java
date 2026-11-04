/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x position of the bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getPipeWidth();
        
        // Top pipe bounding box
        double topPipeTop = pipe.getTopPipeY();
        double topPipeBottom = topPipeTop + pipe.getTopPipeHeight();
        
        // Bottom pipe bounding box
        double bottomPipeTop = pipe.getBottomPipeY();
        double bottomPipeBottom = bottomPipeTop + pipe.getBottomPipeHeight();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > topPipeTop && 
                                   birdTop < topPipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        return topPipeCollision || bottomPipeCollision;
    }
}