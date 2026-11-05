/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It provides methods to check if a collision has occurred during the game.
 */
public class CollisionDetector {
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the pipe for collision detection */
    private static final int PIPE_HEIGHT = 500;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeWidth = pipe.getWidth();
        int pipeGap = pipe.getGap();
        
        // Define the boundaries of the bird
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define the boundaries of the top pipe
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = pipeTopHeight;
        
        // Define the boundaries of the bottom pipe
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = pipeTopHeight + pipeGap;
        int bottomPipeBottom = PIPE_HEIGHT;
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = (birdRight > topPipeLeft && 
                                    birdLeft < topPipeRight && 
                                    birdBottom > topPipeTop && 
                                    birdTop < topPipeBottom);
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = (birdRight > bottomPipeLeft && 
                                       birdLeft < bottomPipeRight && 
                                       birdBottom > bottomPipeTop && 
                                       birdTop < bottomPipeBottom);
        
        // Return true if either pipe collision occurs
        return topPipeCollision || bottomPipeCollision;
    }
}