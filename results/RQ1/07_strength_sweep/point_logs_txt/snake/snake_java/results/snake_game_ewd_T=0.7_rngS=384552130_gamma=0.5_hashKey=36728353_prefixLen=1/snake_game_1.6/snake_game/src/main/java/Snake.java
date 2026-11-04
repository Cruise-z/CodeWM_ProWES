/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of snake parts (head and body segments) */
    private java.util.List<java.awt.Point> snakeParts;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The previous direction of the snake's movement */
    private Direction previousDirection;
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.snakeParts = new java.util.ArrayList<>();
        // Initialize snake with 3 parts at the center of the map
        int startX = 10;
        int startY = 10;
        snakeParts.add(new java.awt.Point(startX, startY));      // Head
        snakeParts.add(new java.awt.Point(startX, startY + 1));  // Body segment 1
        snakeParts.add(new java.awt.Point(startX, startY + 2));  // Body segment 2
        
        this.direction = Direction.UP;
        this.previousDirection = Direction.UP;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail segment is removed.
     */
    public void move() {
        if (snakeParts.isEmpty()) {
            return;
        }
        
        // Store previous direction
        previousDirection = direction;
        
        // Get the current head position
        java.awt.Point head = snakeParts.get(0);
        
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
        
        // Add new head position at the beginning
        snakeParts.add(0, newHead);
        
        // Remove the last segment (tail)
        snakeParts.remove(snakeParts.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment will be added at the position where the tail currently is.
     */
    public void grow() {
        if (snakeParts.isEmpty()) {
            return;
        }
        
        // Get the tail position (last element)
        java.awt.Point tail = snakeParts.get(snakeParts.size() - 1);
        
        // Add a new segment at the tail position
        snakeParts.add(tail);
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return The head of the snake as a Point object
     */
    public java.awt.Point getHead() {
        if (snakeParts.isEmpty()) {
            return null;
        }
        return snakeParts.get(0);
    }
    
    /**
     * Gets the list of all snake parts.
     *
     * @return The list of snake parts
     */
    public java.util.List<java.awt.Point> getParts() {
        return new java.util.ArrayList<>(snakeParts);
    }
    
    /**
     * Sets the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite to current direction).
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
     * Gets the current direction of the snake.
     *
     * @return The current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Checks if the snake has collided with itself.
     * Collision occurs when the head touches any body segment.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        if (snakeParts.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = snakeParts.get(0);
        
        // Check if head collides with any body segment (skip the head itself)
        for (int i = 1; i < snakeParts.size(); i++) {
            if (head.equals(snakeParts.get(i))) {
                return true;
            }
        }
        
        return false;
    }
}