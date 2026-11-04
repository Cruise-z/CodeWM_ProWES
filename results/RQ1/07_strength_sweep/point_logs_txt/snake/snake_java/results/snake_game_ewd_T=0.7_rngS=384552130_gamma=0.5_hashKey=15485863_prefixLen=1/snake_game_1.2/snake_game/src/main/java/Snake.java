/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial length of the snake
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    // Constructor initializes the snake with default values
    public Snake() {
        // Initialize body with default size
        this.body = new int[INITIAL_LENGTH][2];
        
        // Initialize direction to right
        this.direction = Direction.RIGHT;
        
        // Initialize snake at the center of the map
        int startX = 10;
        int startY = 10;
        
        // Place the snake's head at the starting position
        body[0][0] = startX;
        body[0][1] = startY;
        
        // Place the rest of the body segments
        for (int i = 1; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i;
            body[i][1] = startY;
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Save the current head position
        int[] newHead = {body[0][0], body[0][1]};
        
        // Update head position based on direction
        switch (direction) {
            case UP:
                newHead[1] -= 1;
                break;
            case DOWN:
                newHead[1] += 1;
                break;
            case LEFT:
                newHead[0] -= 1;
                break;
            case RIGHT:
                newHead[0] += 1;
                break;
        }
        
        // Shift all body segments one position to the front
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set the new head position
        body[0][0] = newHead[0];
        body[0][1] = newHead[1];
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This method should be called when the snake eats food.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (last segment of the old body)
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the body with the new larger body
        body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return An array containing x and y coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from up to down).
     * 
     * @param direction The new direction for the snake
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }
    
    /**
     * Gets the current direction of the snake.
     * 
     * @return The current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the full body of the snake.
     * 
     * @return A copy of the snake's body segments
     */
    public int[][] getBody() {
        // Return a deep copy to prevent external modification
        int[][] copy = new int[body.length][2];
        for (int i = 0; i < body.length; i++) {
            copy[i][0] = body[i][0];
            copy[i][1] = body[i][1];
        }
        return copy;
    }
}