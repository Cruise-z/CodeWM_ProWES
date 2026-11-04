/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any dependencies on UI or environment.
 */
public class CollisionDetector {
    
    /** The width of the bird. */
    private static final int BIRD_WIDTH = 30;
    
    /** The height of the bird. */
    private static final int BIRD_HEIGHT = 30;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The height of the screen. */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= 0 || bird.getYPosition() >= SCREEN_HEIGHT - BIRD_HEIGHT) {
            return true;
        }
        
        // Check if bird collides with pipe
        if (isBirdCollidingWithPipe(bird, pipe)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to determine if the bird is colliding with a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    private boolean isBirdCollidingWithPipe(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        double birdX = 0; // Bird is always at x=0
        double birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        double pipeX = pipe.getXPosition();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomHeight = pipe.getBottomHeight();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH && 
            birdY < pipeTopHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH && 
            birdY + BIRD_HEIGHT > SCREEN_HEIGHT - pipeBottomHeight) {
            return true;
        }
        
        return false;
    }
}