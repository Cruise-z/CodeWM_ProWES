/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial size of the snake
    private static final int INITIAL_SIZE = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    // Constructor initializes the snake with default values
    public Snake() {
        // Initialize the snake body with default size
        this.body = new int[INITIAL_SIZE][2];
        
        // Set initial direction to right
        this.direction = Direction.RIGHT;
        
        // Initialize snake body positions (example starting position)
        // This is a simple initialization - in a real game this would be more complex
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body[i][0] = INITIAL_SIZE - i;  // X coordinate
            body[i][1] = 0;                 // Y coordinate
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get current head position
        int[] head = body[0];
        
        // Calculate new head position based on direction
        int newX = head[0];
        int newY = head[1];
        
        switch (direction) {
            case UP:
                newY--;
                break;
            case DOWN:
                newY++;
                break;
            case LEFT:
                newX--;
                break;
            case RIGHT:
                newX++;
                break;
        }
        
        // Shift all body segments to the next position
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set new head position
        body[0][0] = newX;
        body[0][1] = newY;
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment will be positioned where the tail currently is.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the end (tail position)
        int[] tail = body[body.length - 1];
        newBody[newBody.length - 1][0] = tail[0];
        newBody[newBody.length - 1][1] = tail[1];
        
        // Replace old body with new one
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return an array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return body[0];
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction for the snake
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction of the snake
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Gets the full body of the snake.
     *
     * @return a copy of the snake's body segments
     */
    public int[][] getBody() {
        // Return a copy to prevent external modification
        int[][] copy = new int[body.length][2];
        for (int i = 0; i < body.length; i++) {
            copy[i][0] = body[i][0];
            copy[i][1] = body[i][1];
        }
        return copy;
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}