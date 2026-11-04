/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of snake body parts */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int DEFAULT_SIZE = 3;
    
    /** The initial direction of the snake */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default size and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = INITIAL_DIRECTION;
        
        // Initialize snake body with default size
        initializeDefaultBody();
    }
    
    /**
     * Initializes the snake body with default positions.
     */
    private void initializeDefaultBody() {
        // Start snake at position (5, 5) - this is arbitrary for demonstration
        java.awt.Point startPosition = new java.awt.Point(5, 5);
        
        // Create snake body segments
        for (int i = 0; i < DEFAULT_SIZE; i++) {
            // Place snake parts horizontally to the left
            body.add(new java.awt.Point(startPosition.x - i, startPosition.y));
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
        
        // Get the current head position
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
        
        // Add new head position to the front
        body.add(0, newHead);
        
        // Remove the last segment (tail) to maintain length
        body.remove(body.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(tail);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite).
     *
     * @param direction The new direction for the snake
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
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
     * @return The direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return The head position as a Point
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return The list of body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake collides with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        if (body.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = body.get(0);
        
        // Check if head collides with any body segment (excluding the head itself)
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}