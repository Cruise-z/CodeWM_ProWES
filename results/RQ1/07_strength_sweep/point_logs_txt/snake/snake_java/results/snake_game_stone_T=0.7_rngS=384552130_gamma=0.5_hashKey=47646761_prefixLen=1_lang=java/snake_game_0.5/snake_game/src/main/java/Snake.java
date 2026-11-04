/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    // Default initial position of the snake
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments represented as positions (x, y)
    private java.util.List<java.awt.Point> body;
    
    // Direction of snake movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake with one segment at the initial position
        this.body.add(new java.awt.Point(INITIAL_X, INITIAL_Y));
    }
    
    /**
     * Initializes the snake by resetting its body and direction.
     */
    public void initialize() {
        // Clear existing body segments
        this.body.clear();
        
        // Add initial segment
        this.body.add(new java.awt.Point(INITIAL_X, INITIAL_Y));
        
        // Reset direction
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
        
        // Add new head position to the beginning of the body
        body.add(0, newHead);
        
        // Remove the last segment (tail)
        body.remove(body.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return Point representing the head position
     */
    public java.awt.Point getHeadPosition() {
        return body.get(0);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if collision detected, false otherwise
     */
    public boolean checkSelfCollision() {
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
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly backwards).
     *
     * @param newDirection the new direction to set
     */
    public void setDirection(Direction newDirection) {
        // Prevent 180-degree turn
        if ((direction == Direction.UP && newDirection == Direction.DOWN) ||
            (direction == Direction.DOWN && newDirection == Direction.UP) ||
            (direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
            (direction == Direction.RIGHT && newDirection == Direction.LEFT)) {
            return;
        }
        
        this.direction = newDirection;
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}