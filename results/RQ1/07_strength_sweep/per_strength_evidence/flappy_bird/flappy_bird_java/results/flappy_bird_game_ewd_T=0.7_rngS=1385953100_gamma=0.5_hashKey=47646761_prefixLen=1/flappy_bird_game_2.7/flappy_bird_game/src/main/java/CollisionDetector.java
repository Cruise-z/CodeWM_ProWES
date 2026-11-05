/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird the bird object
     * @return true if the bird hits the ground, false otherwise
     */
    public boolean checkGroundCollision(Bird bird) {
        return bird.getY() + bird.getHeight() > 600; // Ground is at y=600
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird the bird object
     * @return true if the bird hits the ceiling, false otherwise
     */
    public boolean checkCeilingCollision(Bird bird) {
        return bird.getY() < 0; // Ceiling is at y=0
    }
    
    /**
     * Checks if the bird collides with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if there is a collision, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird boundaries
        double birdLeft = 0; // Bird is always at x=0
        double birdRight = bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = bird.getY() + bird.getHeight();
        
        // Get pipe boundaries
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTopBottomY = pipe.getTopPipeBottomY();
        double pipeBottomTopY = pipe.getBottomPipeTopY();
        
        // Check if bird is within pipe's horizontal range
        if (birdRight > pipeLeft && birdLeft < pipeRight) {
            // Check collision with top pipe
            if (birdBottom > pipeTopBottomY) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdTop < pipeBottomTopY) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks for all possible collisions in the game.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if any collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        return checkGroundCollision(bird) || 
               checkCeilingCollision(bird) || 
               checkPipeCollision(bird, pipe);
    }
}