/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default snake initial length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private java.util.List<java.awt.Point> body;
    
    // Direction of snake movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with default properties.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake at the center of the map
        int startX = 10;
        int startY = 10;
        
        // Create initial body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.translate(0, -1);
                break;
            case DOWN:
                newHead.translate(0, 1);
                break;
            case LEFT:
                newHead.translate(-1, 0);
                break;
            case RIGHT:
                newHead.translate(1, 0);
                break;
        }
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove tail segment to maintain snake length
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the same position as the tail
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return The head position as a Point object
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't reverse directly).
     *
     * @param direction New direction for the snake
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turn
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return Current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets all segments of the snake.
     *
     * @return List of snake segments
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
        if (body.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = body.get(0);
        // Check if head collides with any body segment except the head itself
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Enum representing the possible directions for snake movement.
 */
enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
}