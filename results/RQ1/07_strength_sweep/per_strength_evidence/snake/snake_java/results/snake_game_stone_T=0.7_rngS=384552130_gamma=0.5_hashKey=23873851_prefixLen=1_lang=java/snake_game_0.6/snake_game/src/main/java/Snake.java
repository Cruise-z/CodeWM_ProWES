/**
 * Snake represents the player's snake in the game.
 * It handles movement, growth, and provides access to the snake's head position.
 */
public class Snake {
    // Default snake initial length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as coordinates (x, y)
    private int[][] body;
    
    // Current direction of movement (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        // Initialize body array with default length
        this.body = new int[INITIAL_LENGTH][2];
        this.direction = 1; // Start moving to the right
        
        // Initialize snake at the center of the map (assuming map size is 20x20)
        int startX = 10;
        int startY = 10;
        
        // Set initial positions for each segment
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i; // X coordinate decreases for initial horizontal snake
            body[i][1] = startY;    // Y coordinate remains the same
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Save the current tail position before updating
        int[] oldTail = {body[body.length - 1][0], body[body.length - 1][1]};
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on current direction
        switch (direction) {
            case 0: // Up
                body[0][1]--;
                break;
            case 1: // Right
                body[0][0]++;
                break;
            case 2: // Down
                body[0][1]++;
                break;
            case 3: // Left
                body[0][0]--;
                break;
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional element
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (same position as last segment)
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the body reference
        body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return an array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param newDirection the new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int newDirection) {
        // Prevent 180-degree turn
        if ((direction == 0 && newDirection != 2) ||
            (direction == 1 && newDirection != 3) ||
            (direction == 2 && newDirection != 0) ||
            (direction == 3 && newDirection != 1)) {
            direction = newDirection;
        }
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction (0: up, 1: right, 2: down, 3: left)
     */
    public int getDirection() {
        return direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return a 2D array representing the snake's body segments
     */
    public int[][] getBody() {
        return body;
    }
}