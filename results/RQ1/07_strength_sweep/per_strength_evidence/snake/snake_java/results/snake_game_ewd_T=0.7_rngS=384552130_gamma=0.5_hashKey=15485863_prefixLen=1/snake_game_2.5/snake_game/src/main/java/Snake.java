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
        // Initialize the snake body with default length
        this.body = new int[INITIAL_LENGTH][2];
        
        // Set initial direction to right
        this.direction = Direction.RIGHT;
        
        // Initialize the snake at the center of the map
        int startX = 10;
        int startY = 10;
        
        // Place the head at the starting position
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
        // Store the current head position
        int[] newHead = {body[0][0], body[0][1]};
        
        // Update head position based on direction
        switch (direction) {
            case UP:
                newHead[1]--;
                break;
            case DOWN:
                newHead[1]++;
                break;
            case LEFT:
                newHead[0]--;
                break;
            case RIGHT:
                newHead[0]++;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set the new head position
        body[0][0] = newHead[0];
        body[0][1] = newHead[1];
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with increased size
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail position
        int tailIndex = body.length - 1;
        int[] tail = {body[tailIndex][0], body[tailIndex][1]};
        newBody[newBody.length - 1][0] = tail[0];
        newBody[newBody.length - 1][1] = tail[1];
        
        // Replace old body with new one
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return an array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Changes the direction of the snake movement.
     * 
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     * 
     * @return the current direction
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Gets all body segments of the snake.
     * 
     * @return a copy of the body segments array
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
}