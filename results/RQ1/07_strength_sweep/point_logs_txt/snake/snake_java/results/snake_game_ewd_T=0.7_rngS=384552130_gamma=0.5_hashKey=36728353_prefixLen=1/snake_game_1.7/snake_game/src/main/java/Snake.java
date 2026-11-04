/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    /** The body segments of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The initial position of the snake's head */
    private static final java.awt.Point INITIAL_HEAD_POSITION = new java.awt.Point(10, 10);
    
    /**
     * Enum representing the possible directions the snake can move
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor initializes the snake with default values
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        initializeBody();
    }
    
    /**
     * Initializes the snake body with the initial length
     */
    private void initializeBody() {
        // Clear any existing body segments
        body.clear();
        
        // Add segments to form the initial snake
        java.awt.Point head = new java.awt.Point(INITIAL_HEAD_POSITION);
        body.add(head);
        
        // Add tail segments
        for (int i = 1; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(head.x - i, head.y));
        }
    }
    
    /**
     * Moves the snake in its current direction
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head);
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
        
        // Add the new head position to the front of the body
        body.add(0, newHead);
        
        // Remove the last segment (tail) to maintain snake length
        body.remove(body.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the position of the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail));
    }
    
    /**
     * Resets the snake to its initial state
     */
    public void reset() {
        direction = Direction.RIGHT;
        initializeBody();
    }
    
    /**
     * Gets the head position of the snake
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
     * Checks if the snake has collided with itself
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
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
    
    /**
     * Sets the direction of the snake
     *
     * @param direction The new direction to set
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
     * Gets the current direction of the snake
     *
     * @return The current direction
     */
    public Direction getDirection() {
        return direction;
    }
}