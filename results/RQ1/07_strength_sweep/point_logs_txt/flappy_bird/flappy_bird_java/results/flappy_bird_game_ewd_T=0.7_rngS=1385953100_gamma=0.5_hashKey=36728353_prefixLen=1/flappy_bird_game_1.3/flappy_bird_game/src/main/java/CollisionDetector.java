/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = bird.getX();
        double birdRight = bird.getX() + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = bird.getY() + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomHeight = pipe.getBottomHeight();
        
        // Check if bird's right edge is to the left of pipe's left edge
        if (birdRight < pipeLeft) {
            return false;
        }
        
        // Check if bird's left edge is to the right of pipe's right edge
        if (birdLeft > pipeRight) {
            return false;
        }
        
        // Check if bird's bottom edge is above pipe's top height
        if (birdBottom < pipeTopHeight) {
            return false;
        }
        
        // Check if bird's top edge is below pipe's bottom height
        if (birdTop > 600 - pipeBottomHeight) {
            return false;
        }
        
        // If all conditions above are false, there is a collision
        return true;
    }
}