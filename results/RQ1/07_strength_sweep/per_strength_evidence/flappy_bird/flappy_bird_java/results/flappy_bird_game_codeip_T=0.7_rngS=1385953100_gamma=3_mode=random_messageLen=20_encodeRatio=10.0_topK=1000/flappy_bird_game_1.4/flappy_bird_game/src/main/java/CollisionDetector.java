/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap between pipes */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird coordinates and dimensions
        int birdX = bird.getX();
        int birdY = bird.getY();
        
        // Get pipe coordinates and dimensions
        int pipeX = pipe.getX();
        int topPipeY = pipe.getTopPipeY();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeY = pipe.getBottomPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = (
            birdX + BIRD_WIDTH > pipeX &&
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > topPipeY &&
            birdY < topPipeY + topPipeHeight
        );
        
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = (
            birdX + BIRD_WIDTH > pipeX &&
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > bottomPipeY &&
            birdY < bottomPipeY + bottomPipeHeight
        );
        
        // Return true if either pipe collides with the bird
        return topPipeCollision || bottomPipeCollision;
    }
}