/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides access to its head position.
 */
public class Snake {
    // Default snake length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current direction of movement (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    /**
     * Constructs a new Snake with an initial position and direction.
     * The snake starts at the center of the map, facing right.
     */
    public Snake() {
        // Initialize body with default length
        this.body = new int[INITIAL_LENGTH][2];
        
        // Start in the middle of the map
        int startX = 10;
        int startY = 10;
        
        // Initialize each segment
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i;  // X coordinate decreases to the left
            body[i][1] = startY;      // Y coordinate stays the same
        }
        
        // Initial direction is to the right
        this.direction = 1;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
     */
    public void move() {
        // Save the current head position
        int[] newHead = {body[0][0], body[0][1]};
        
        // Update head position based on direction
        switch (direction) {
            case 0: // Up
                newHead[1]--;
                break;
            case 1: // Right
                newHead[0]++;
                break;
            case 2: // Down
                newHead[1]++;
                break;
            case 3: // Left
                newHead[0]--;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set new head position
        body[0][0] = newHead[0];
        body[0][1] = newHead[1];
    }
    
    /**
     * Increases the snake's length by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (last segment)
        // The new segment is placed at the same position as the old last segment
        newBody[body.length][0] = body[body.length - 1][0];
        newBody[body.length][1] = body[body.length - 1][1];
        
        // Replace the body reference
        body = newBody;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return An array containing [x, y] coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Sets the direction of the snake's movement.
     *
     * @param direction The new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return The direction (0: up, 1: right, 2: down, 3: left)
     */
    public int getDirection() {
        return direction;
    }
}