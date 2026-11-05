/**
 * Snake represents the player's snake in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default snake length
    private static final int DEFAULT_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private final java.util.List<java.awt.Point> body;
    
    // Current direction of the snake movement
    private java.awt.Point direction;
    
    /**
     * Initializes a new snake with default properties.
     * The snake starts at the center of the map with a default length.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = new java.awt.Point(1, 0); // Start moving right
        
        // Initialize snake body at center (will be set properly in game initialization)
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            this.body.add(new java.awt.Point(0, 0));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Calculate new head position based on current direction
        java.awt.Point head = body.get(0);
        java.awt.Point newHead = new java.awt.Point(
            head.x + direction.x,
            head.y + direction.y
        );
        
        // Add new head position to beginning of body list
        body.add(0, newHead);
        
        // Remove the last segment (tail) to simulate movement
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     * This is called when the snake consumes food.
     */
    public void grow() {
        // Get the position of the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the same position as the tail
        body.add(tail);
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return The head position as a Point object
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }
    
    /**
     * Sets the direction of the snake movement.
     * Prevents 180-degree turns (can't reverse direction directly).
     *
     * @param newDirection The new direction vector as a Point object
     */
    public void setDirection(java.awt.Point newDirection) {
        // Prevent reversing direction directly
        if (newDirection.x != -direction.x || newDirection.y != -direction.y) {
            this.direction = newDirection;
        }
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return The direction vector as a Point object
     */
    public java.awt.Point getDirection() {
        return direction;
    }
    
    /**
     * Gets the complete body of the snake.
     *
     * @return A copy of the snake's body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}