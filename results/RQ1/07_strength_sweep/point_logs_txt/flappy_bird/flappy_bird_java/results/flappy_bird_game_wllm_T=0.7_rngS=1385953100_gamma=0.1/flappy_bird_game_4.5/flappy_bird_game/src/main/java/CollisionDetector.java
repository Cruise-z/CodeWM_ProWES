/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * This class implements pure rules for detecting collisions in the game.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /**
     * Detect collision between the bird and pipes.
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
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getPipeWidth();
        
        // Define bird's bounding box
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define top pipe's bounding box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe's bounding box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 400 - bottomPipeHeight;
        int bottomPipeBottom = 400;
        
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
        
        // Return true if collision occurs with either pipe
        return topCollision || bottomCollision;
    }
}