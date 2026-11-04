/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 0; // Bird is always at x=0
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopHeight();
        double pipeBottomTop = pipe.getBottomPipeY();
        double pipeBottomBottom = pipeBottomTop + pipe.getBottomPipeHeight();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = (
            birdRight > pipeLeft &&
            birdLeft < pipeRight &&
            birdBottom > pipeTop &&
            birdTop < pipeBottom
        );
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = (
            birdRight > pipeLeft &&
            birdLeft < pipeRight &&
            birdBottom > pipeBottomTop &&
            birdTop < pipeBottomBottom
        );
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Checks if the bird hits the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        // Assuming screen height is 400
        final int GROUND_LEVEL = 400;
        final int CEILING_LEVEL = 0;
        
        return bird.getY() >= GROUND_LEVEL || bird.getY() <= CEILING_LEVEL;
    }
}