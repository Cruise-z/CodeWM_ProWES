/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird boundaries
        double birdLeft = 0; // Bird is always at x=0 in this simplified model
        double birdRight = bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = bird.getY() + bird.getHeight();
        
        // Get pipe boundaries
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getPipeWidth();
        double pipeTopBottom = pipe.getTopPipeHeight();
        double pipeBottomTop = pipe.getBottomPipeY();
        
        // Check if bird intersects with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > pipeTopBottom;
        
        // Check if bird intersects with bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdTop < pipeBottomTop;
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Checks if the bird has hit the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        // Ground is at y=400 and ceiling is at y=0
        return bird.getY() <= 0 || bird.getY() + bird.getHeight() >= 400;
    }
}