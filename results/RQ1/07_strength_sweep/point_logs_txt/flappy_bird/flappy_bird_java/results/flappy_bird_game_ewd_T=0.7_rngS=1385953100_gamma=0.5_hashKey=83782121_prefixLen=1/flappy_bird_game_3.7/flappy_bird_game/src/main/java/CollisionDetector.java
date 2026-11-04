/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with a pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurred, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopHeight();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = 
            birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > pipeTop && 
            birdTop < pipeBottom;
        
        // Get bottom pipe's coordinates
        double bottomPipeTop = pipe.getBottomPipeTopY();
        double bottomPipeBottom = bottomPipeTop + pipe.getBottomHeight();
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = 
            birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom;
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Checks if the bird has hit the ground or ceiling.
     *
     * @param bird the bird object
     * @return true if collision with ground or ceiling occurred, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        double birdY = bird.getY();
        double birdHeight = bird.getHeight();
        
        // Check if bird hits the ground (y + height >= 400)
        if (birdY + birdHeight >= 400) {
            return true;
        }
        
        // Check if bird hits the ceiling (y <= 0)
        if (birdY <= 0) {
            return true;
        }
        
        return false;
    }
}