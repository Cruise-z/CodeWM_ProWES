/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial snake length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of snake movement (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Constructor initializes the snake with default values
    public Snake() {
        // Initialize body with default length
        this.body = new int[INITIAL_LENGTH][2];
        this.direction = 1; // Start moving to the right
        
        // Initialize snake at the center of the map
        // Assuming map size is large enough for initial placement
        int startX = 10;
        int startY = 10;
        
        // Fill the initial body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i; // X coordinate decreases for initial horizontal snake
            body[i][1] = startY;    // Y coordinate remains constant
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Store the current head position
        int headX = body[0][0];
        int headY = body[0][1];
        
        // Calculate new head position based on direction
        switch (direction) {
            case 0: // Up
                headY--;
                break;
            case 1: // Right
                headX++;
                break;
            case 2: // Down
                headY++;
                break;
            case 3: // Left
                headX--;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Update head position
        body[0][0] = headX;
        body[0][1] = headY;
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This method should be called when the snake consumes food.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (last segment)
        // The new segment should be at the same position as the old tail
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the body reference
        body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return An array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Gets the full body of the snake.
     * 
     * @return A 2D array where each element is [x, y] representing a segment
     */
    public int[][] getBody() {
        return body.clone();
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     * 
     * @param newDirection The new direction (0: up, 1: right, 2: down, 3: left)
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
}