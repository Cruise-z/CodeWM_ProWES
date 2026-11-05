/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial length of the snake
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of positions
    private Position[] body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    // Constructor initializes the snake with default values
    public Snake() {
        this.body = new Position[INITIAL_LENGTH];
        this.direction = Direction.RIGHT;
        
        // Initialize the snake body at the center of the map
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            this.body[i] = new Position(startX - i, startY);
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Shift all body segments forward (except the head)
        for (int i = body.length - 1; i > 0; i--) {
            body[i] = body[i - 1];
        }
        
        // Calculate new head position based on direction
        Position head = body[0];
        switch (direction) {
            case UP:
                body[0] = new Position(head.x, head.y - 1);
                break;
            case DOWN:
                body[0] = new Position(head.x, head.y + 1);
                break;
            case LEFT:
                body[0] = new Position(head.x - 1, head.y);
                break;
            case RIGHT:
                body[0] = new Position(head.x + 1, head.y);
                break;
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This method should be called when the snake eats food.
     */
    public void grow() {
        // Create a new array with one additional slot
        Position[] newBody = new Position[body.length + 1];
        
        // Copy existing body segments
        System.arraycopy(body, 0, newBody, 0, body.length);
        
        // Add new tail segment (same as the old tail)
        Position tail = body[body.length - 1];
        newBody[newBody.length - 1] = new Position(tail.x, tail.y);
        
        // Update reference
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return Position object representing the head coordinates
     */
    public Position getHead() {
        return body[0];
    }
    
    /**
     * Sets the direction of the snake movement.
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
     * Gets the full body of the snake.
     * 
     * @return array of Position objects representing each segment
     */
    public Position[] getBody() {
        return this.body.clone(); // Return a copy to prevent external modification
    }
}