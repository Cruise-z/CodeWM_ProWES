/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird boundaries
        double birdLeft = 50; // Assuming bird starts at x=50
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe boundaries
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTopBottom = pipe.getTopPipeY() + pipe.getTopPipeHeight();
        double pipeBottomTop = pipe.getBottomPipeY();
        
        // Check if bird's bounding box intersects with pipe bounding boxes
        return (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                (birdTop < pipeTopBottom || birdBottom > pipeBottomTop));
    }
    
    /**
     * Checks if the bird collides with the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if collision with ground or ceiling occurs, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        double birdY = bird.getYPosition();
        return birdY <= 0 || birdY >= 400 - bird.getHeight();
    }
}