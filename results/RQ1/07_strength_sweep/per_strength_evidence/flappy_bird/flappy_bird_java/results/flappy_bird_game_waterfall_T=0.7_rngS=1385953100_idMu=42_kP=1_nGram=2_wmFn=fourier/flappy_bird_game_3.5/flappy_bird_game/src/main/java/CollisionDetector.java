/**
 * CollisionDetector class handles the detection of collisions between
 * the bird and pipes in the Flappy Bird game.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision purposes */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision purposes */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default gap between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** Default height of the screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeBottomHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        int pipeGap = pipe.getGap();
        
        // Define boundaries for bird collision area
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define boundaries for top pipe
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = pipeTopHeight;
        
        // Define boundaries for bottom pipe
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = SCREEN_HEIGHT - pipeBottomHeight;
        int bottomPipeBottom = SCREEN_HEIGHT;
        
        // Check if bird collides with top pipe
        boolean topCollision = birdRight > topPipeLeft && 
                               birdLeft < topPipeRight && 
                               birdBottom > topPipeTop && 
                               birdTop < topPipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomCollision = birdRight > bottomPipeLeft && 
                                  birdLeft < bottomPipeRight && 
                                  birdBottom > bottomPipeTop && 
                                  birdTop < bottomPipeBottom;
        
        // Return true if collision detected with either pipe
        return topCollision || bottomCollision;
    }
}