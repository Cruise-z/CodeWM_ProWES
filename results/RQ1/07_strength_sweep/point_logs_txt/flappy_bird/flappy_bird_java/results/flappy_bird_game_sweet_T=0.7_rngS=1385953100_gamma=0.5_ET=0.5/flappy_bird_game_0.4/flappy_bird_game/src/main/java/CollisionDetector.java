/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 40;
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default pipe width for collision detection */
    private static final int PIPE_WIDTH = 80;
    
    /** Default pipe gap for collision detection */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipe the pipe object to check for collisions
     * @param screenHeight the height of the game screen
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int screenHeight) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int pipeWidth = pipe.getWidth();
        int gap = pipe.getGap();
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= screenHeight) {
            return true;
        }
        
        // Check if bird hits the pipe
        // Check if bird is within the horizontal bounds of the pipe
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird is above the top pipe or below the bottom pipe
            if (birdY < topPipeHeight || birdY + BIRD_HEIGHT > topPipeHeight + gap) {
                return true;
            }
        }
        
        return false;
    }
}