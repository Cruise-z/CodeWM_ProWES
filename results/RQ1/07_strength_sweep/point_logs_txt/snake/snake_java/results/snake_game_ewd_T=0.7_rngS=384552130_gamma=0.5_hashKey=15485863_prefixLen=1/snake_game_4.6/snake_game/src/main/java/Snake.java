/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default snake initial length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current direction of the snake (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Initial snake position (x, y)
    private int[] head;
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new int[INITIAL_LENGTH][2];
        this.direction = 1; // Start moving to the right
        this.head = new int[]{5, 5}; // Starting position
        
        // Initialize the snake body
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            this.body[i][0] = head[0] - i;
            this.body[i][1] = head[1];
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts all body segments.
     */
    public void move() {
        // Store the previous head position for body movement
        int[] previousHead = {body[0][0], body[0][1]};
        
        // Update head position based on direction
        switch (direction) {
            case 0: // Up
                head[1]--;
                break;
            case 1: // Right
                head[0]++;
                break;
            case 2: // Down
                head[1]++;
                break;
            case 3: // Left
                head[0]--;
                break;
        }
        
        // Shift body segments
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Update head position
        body[0][0] = head[0];
        body[0][1] = head[1];
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail
        int tailIndex = body.length - 1;
        int[] tail = {body[tailIndex][0], body[tailIndex][1]};
        newBody[newBody.length - 1][0] = tail[0];
        newBody[newBody.length - 1][1] = tail[1];
        
        // Update body reference
        body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return an array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return head;
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from up to down).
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
    
    /**
     * Gets the current body segments of the snake.
     * 
     * @return 2D array representing the positions of each body segment
     */
    public int[][] getBody() {
        return body;
    }
}