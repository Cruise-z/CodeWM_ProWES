/**
 * Detects collisions between game entities in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird The bird entity to check
     * @return true if the bird hits the ground, false otherwise
     */
    public boolean checkGroundCollision(Bird bird) {
        return bird.getY() + bird.getHeight() >= 400; // Ground is at y=400
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird The bird entity to check
     * @return true if the bird hits the ceiling, false otherwise
     */
    public boolean checkCeilingCollision(Bird bird) {
        return bird.getY() <= 0; // Ceiling is at y=0
    }
    
    /**
     * Checks if the bird collides with any pipe.
     * 
     * @param bird The bird entity to check
     * @param pipe The pipe entity to check against
     * @return true if collision occurs, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird bounding box
        double birdLeft = 50; // Bird starts at x=50
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = bird.getY() + bird.getHeight();
        
        // Get pipe bounding boxes
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getPipeWidth();
        double pipeTopHeight = pipe.getTopPipeHeight();
        double pipeBottomStartY = pipeTopHeight + 150; // GAP_SIZE = 150
        double pipeBottomHeight = pipe.getBottomPipeHeight();
        double pipeBottomTop = pipeBottomStartY;
        double pipeBottomBottom = pipeBottomStartY + pipeBottomHeight;
        
        // Check collision with top pipe
        boolean topPipeCollision = birdLeft < pipeRight && 
                                   birdRight > pipeLeft && 
                                   birdTop < pipeTopHeight && 
                                   birdBottom > 0;
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdLeft < pipeRight && 
                                      birdRight > pipeLeft && 
                                      birdTop < pipeBottomBottom && 
                                      birdBottom > pipeBottomTop;
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Checks if the bird has passed a pipe for scoring.
     * 
     * @param bird The bird entity
     * @param pipe The pipe entity
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean checkPassPipe(Bird bird, Pipe pipe) {
        // Bird passes pipe when it crosses the pipe's right edge
        double birdX = 50; // Bird starts at x=50
        double pipeRight = pipe.getX() + pipe.getPipeWidth();
        
        return birdX > pipeRight;
    }
}