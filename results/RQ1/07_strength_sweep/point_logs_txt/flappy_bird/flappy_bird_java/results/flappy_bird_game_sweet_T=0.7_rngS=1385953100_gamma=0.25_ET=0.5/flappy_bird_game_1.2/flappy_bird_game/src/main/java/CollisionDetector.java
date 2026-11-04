/**
 * Detects collisions between the bird and pipes or ground in the Flappy Bird game.
 * Implements pure collision rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Height of the game screen */
    private static final int SCREEN_HEIGHT = 600;
    /** Width of the game screen */
    private static final int SCREEN_WIDTH = 800;
    /** Height of the ground */
    private static final int GROUND_HEIGHT = 50;
    
    /**
     * Detects if there is a collision between the bird and pipes or ground.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground
        if (bird.getYPosition() >= SCREEN_HEIGHT - GROUND_HEIGHT) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (bird.getYPosition() <= 0) {
            return true;
        }
        
        // Get bird's bounding box
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 40;  // Assuming bird width is 40 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe's bounding boxes
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gap = pipe.getGap();
        
        // Top pipe collision detection
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Bottom pipe collision detection
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > SCREEN_HEIGHT - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
}