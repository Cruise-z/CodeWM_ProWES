/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the pipe or ground/ceiling.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @param screenHeight the height of the game screen
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int screenHeight) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= 0 || bird.getYPosition() + bird.getHeight() >= screenHeight) {
            return true;
        }
        
        // Check if bird hits the pipe
        return checkPipeCollision(bird, pipe);
    }
    
    /**
     * Helper method to check if bird collides with a pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    private boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box
        int birdLeft = 50; // Fixed x position of bird
        int birdRight = birdLeft + bird.getWidth();
        int birdTop = (int) bird.getYPosition();
        int birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding boxes (top and bottom)
        int pipeLeft = (int) pipe.getXPosition();
        int pipeRight = pipeLeft + Pipe.getPipeWidth();
        int pipeTopHeight = (int) pipe.getTopPipeHeight();
        int pipeBottomY = (int) pipe.getBottomPipeY();
        
        // Check collision with top pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > 0 && 
            birdTop < pipeTopHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > pipeBottomY && 
            birdTop < screenHeight) {
            return true;
        }
        
        return false;
    }
}