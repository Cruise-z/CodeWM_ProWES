/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the pipe or ground/ceiling.
     * 
     * @param bird The bird object to check for collisions.
     * @param pipe The pipe object to check for collisions.
     * @return true if a collision occurs, false otherwise.
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTopHeight = pipe.getTopPipeHeight();
        double pipeBottomStart = pipeTopHeight + 150; // GAP_SIZE = 150
        double pipeBottomHeight = pipe.getBottomPipeHeight();
        double pipeBottom = pipeBottomStart + pipeBottomHeight;
        
        // Check if bird's bounding box intersects with pipe's top or bottom
        boolean collisionWithTopPipe = (birdRight > pipeLeft && 
                                       birdLeft < pipeRight && 
                                       birdBottom > 0 && 
                                       birdTop < pipeTopHeight);
        
        boolean collisionWithBottomPipe = (birdRight > pipeLeft && 
                                          birdLeft < pipeRight && 
                                          birdBottom > pipeBottomStart && 
                                          birdTop < pipeBottom);
        
        // Check if bird hits the ground or ceiling
        boolean collisionWithGround = birdBottom >= 400; // Screen height = 400
        boolean collisionWithCeiling = birdTop <= 0;
        
        return collisionWithTopPipe || collisionWithBottomPipe || collisionWithGround || collisionWithCeiling;
    }
}