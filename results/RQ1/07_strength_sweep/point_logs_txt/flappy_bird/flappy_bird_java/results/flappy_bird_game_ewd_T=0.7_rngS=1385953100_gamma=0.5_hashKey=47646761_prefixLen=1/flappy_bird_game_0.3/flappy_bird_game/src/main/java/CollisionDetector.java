/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 20;
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 20;
    
    /** Default height of the pipe */
    private static final int PIPE_HEIGHT = 300;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        int pipeWidth = pipe.getPipeWidth();
        int pipeHeight = pipe.getPipeHeight();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = (
            birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY < topPipeY
        );
        
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = (
            birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY + BIRD_HEIGHT > bottomPipeY
        );
        
        // Return true if either pipe has collided with the bird
        return topPipeCollision || bottomPipeCollision;
    }
}