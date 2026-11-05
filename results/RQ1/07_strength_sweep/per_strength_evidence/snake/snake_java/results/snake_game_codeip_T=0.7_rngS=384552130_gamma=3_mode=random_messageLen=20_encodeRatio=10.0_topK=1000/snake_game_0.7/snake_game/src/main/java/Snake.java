/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    // Default snake length
    private static final int DEFAULT_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current direction of the snake (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Initial snake position
    private int[] headPosition;
    
    /**
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new int[DEFAULT_LENGTH][2];
        this.direction = 1; // Start moving to the right
        this.headPosition = new int[]{0, 0};
        
        // Initialize snake body at starting position
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body[i][0] = headPosition[0] - i;
            body[i][1] = headPosition[1];
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Save the current head position
        int[] oldHead = {body[0][0], body[0][1]};
        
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
        
        // Move each body segment to the position of the previous segment
        for (int i = 1; i < body.length; i++) {
            int[] temp = {body[i][0], body[i][1]};
            body[i][0] = oldHead[0];
            body[i][1] = oldHead[1];
            oldHead = temp;
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new body array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (last segment)
        int tailIndex = body.length - 1;
        newBody[newBody.length - 1][0] = body[tailIndex][0];
        newBody[newBody.length - 1][1] = body[tailIndex][1];
        
        // Update body reference
        body = newBody;
    }
    
    /**
     * Resets the snake to its initial state.
     * Clears the body and resets to default position and direction.
     */
    public void reset() {
        // Reset direction to right
        direction = 1;
        
        // Reset head position
        headPosition[0] = 0;
        headPosition[1] = 0;
        
        // Reinitialize body
        body = new int[DEFAULT_LENGTH][2];
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body[i][0] = headPosition[0] - i;
            body[i][1] = headPosition[1];
        }
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return An array containing [x, y] coordinates of the head
     */
    public int[] getHead() {
        return new int[]{headPosition[0], headPosition[1]};
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from up to down).
     *
     * @param newDirection The new direction (0: up, 1: right, 2: down, 3: left)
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