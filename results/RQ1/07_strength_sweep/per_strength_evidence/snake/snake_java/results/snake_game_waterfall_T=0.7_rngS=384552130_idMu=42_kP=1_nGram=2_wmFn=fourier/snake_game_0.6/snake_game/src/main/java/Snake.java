/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    // Default snake size
    private static final int DEFAULT_SIZE = 3;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current direction of the snake (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Initial snake position
    private int[] headPosition;
    
    /**
     * Constructor initializes the snake with default size and position.
     */
    public Snake() {
        this.body = new int[DEFAULT_SIZE][2];
        this.direction = 1; // Start moving to the right
        this.headPosition = new int[]{0, 0};
        
        // Initialize snake body at starting position
        for (int i = 0; i < DEFAULT_SIZE; i++) {
            body[i][0] = headPosition[0] - i;
            body[i][1] = headPosition[1];
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts all body segments.
     */
    public void move() {
        // Save current head position
        int[] previousHead = {body[0][0], body[0][1]};
        
        // Move head according to direction
        switch (direction) {
            case 0: // Up
                headPosition[1]--;
                break;
            case 1: // Right
                headPosition[0]++;
                break;
            case 2: // Down
                headPosition[1]++;
                break;
            case 3: // Left
                headPosition[0]--;
                break;
        }
        
        // Update head position in body array
        body[0][0] = headPosition[0];
        body[0][1] = headPosition[1];
        
        // Shift all body segments
        for (int i = 1; i < body.length; i++) {
            int[] temp = {body[i][0], body[i][1]};
            body[i][0] = previousHead[0];
            body[i][1] = previousHead[1];
            previousHead = temp;
        }
    }
    
    /**
     * Increases the size of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        System.arraycopy(body, 0, newBody, 0, body.length);
        
        // Add new segment at the tail (last segment)
        int[] tail = body[body.length - 1];
        newBody[newBody.length - 1][0] = tail[0];
        newBody[newBody.length - 1][1] = tail[1];
        
        // Update body reference
        body = newBody;
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        // Reset direction
        direction = 1;
        
        // Reset head position
        headPosition[0] = 0;
        headPosition[1] = 0;
        
        // Reinitialize body
        body = new int[DEFAULT_SIZE][2];
        for (int i = 0; i < DEFAULT_SIZE; i++) {
            body[i][0] = headPosition[0] - i;
            body[i][1] = headPosition[1];
        }
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return an array containing [x, y] coordinates of the head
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
        // Prevent 180-degree turns
        if ((direction == 0 && newDirection != 2) ||
            (direction == 1 && newDirection != 3) ||
            (direction == 2 && newDirection != 0) ||
            (direction == 3 && newDirection != 1)) {
            direction = newDirection;
        }
    }
}