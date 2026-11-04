/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default snake initial position (head at center)
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments (head is at index 0)
    private java.util.List<java.awt.Point> body;
    
    // Direction of snake movement (default right)
    private Direction direction;
    
    /**
     * Constructor initializes the snake with a default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.body.add(new java.awt.Point(INITIAL_X, INITIAL_Y));
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
        }
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove tail (last segment)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position (last segment)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(tail);
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return Point representing the head position
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction to set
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
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return List of Points representing the snake body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Checks if the snake collides with itself.
     *
     * @return true if snake collides with itself, false otherwise
     */
    public boolean collidesWithSelf() {
        java.awt.Point head = getHead();
        // Check if head collides with any body segment except the head itself
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
}