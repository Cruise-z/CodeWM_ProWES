/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements the pure rule logic for collision detection.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird the bird object to check
     * @return true if the bird hits the ground, false otherwise
     */
    public boolean checkGroundCollision(Bird bird) {
        return bird.getYPosition() + bird.getHeight() > 400;
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird the bird object to check
     * @return true if the bird hits the ceiling, false otherwise
     */
    public boolean checkCeilingCollision(Bird bird) {
        return bird.getYPosition() < 0;
    }
    
    /**
     * Checks if the bird collides with any pipe.
     * 
     * @param bird the bird object to check
     * @param pipe the pipe object to check against
     * @return true if there is a collision, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box
        int birdLeft = 50; // Fixed x position of bird
        int birdRight = birdLeft + bird.getWidth();
        int birdTop = (int) bird.getYPosition();
        int birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding boxes
        int pipeLeft = (int) pipe.getXPosition();
        int pipeRight = pipeLeft + pipe.getPipeWidth();
        
        // Top pipe
        int topPipeTop = 0;
        int topPipeBottom = (int) pipe.getTopPipeHeight();
        
        // Bottom pipe
        int bottomPipeTop = (int) pipe.getBottomPipeY();
        int bottomPipeBottom = 400;
        
        // Check collision with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                  birdLeft < pipeRight && 
                                  birdBottom > topPipeTop && 
                                  birdTop < topPipeBottom;
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                     birdLeft < pipeRight && 
                                     birdBottom > bottomPipeTop && 
                                     birdTop < bottomPipeBottom;
        
        return topPipeCollision || bottomPipeCollision;
    }
}