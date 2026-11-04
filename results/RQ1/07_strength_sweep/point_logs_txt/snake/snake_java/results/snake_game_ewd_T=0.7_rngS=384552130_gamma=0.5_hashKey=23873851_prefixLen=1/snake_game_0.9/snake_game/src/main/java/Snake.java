/**
 * Snake represents the player's snake in the game.
 * It handles movement, growth, and provides access to the snake's head position.
 */
public class Snake {
    private int[] head;
    private int[][] body;
    private static final int INITIAL_LENGTH = 3;
    private static final int MAX_BODY_LENGTH = 100;
    
    /**
     * Initializes the snake with a default position and length.
     */
    public Snake() {
        // Initialize snake at the center of the map
        this.head = new int[]{10, 10};
        this.body = new int[INITIAL_LENGTH][2];
        
        // Set initial body segments relative to head
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            this.body[i] = new int[]{10, 10 - i};
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
     */
    public void move() {
        // Store the current head position
        int[] oldHead = new int[]{head[0], head[1]};
        
        // Move head one step forward (assuming movement to the right for now)
        // In a full implementation, this would depend on direction
        head[0] += 1;
        
        // Shift body segments to follow the head
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i-1][0];
            body[i][1] = body[i-1][1];
        }
        
        // Set the first body segment to the old head position
        if (body.length > 0) {
            body[0][0] = oldHead[0];
            body[0][1] = oldHead[1];
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new body array with increased size
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail
        // The new segment is positioned where the last segment was before growth
        newBody[body.length][0] = body[body.length - 1][0];
        newBody[body.length][1] = body[body.length - 1][1];
        
        // Update the body reference
        body = newBody;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return an array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return head;
    }
    
    /**
     * Gets the current body positions of the snake.
     *
     * @return a 2D array where each element is [x, y] coordinate of a body segment
     */
    public int[][] getBody() {
        return body;
    }
}