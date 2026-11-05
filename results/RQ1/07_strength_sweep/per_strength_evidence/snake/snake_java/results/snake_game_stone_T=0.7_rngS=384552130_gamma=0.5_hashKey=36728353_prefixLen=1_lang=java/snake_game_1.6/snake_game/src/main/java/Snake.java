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
        this.snakeParts.add(new java.awt.Point(startX, startY));
        this.snakeParts.add(new java.awt.Point(startX - 1, startY));
        this.snakeParts.add(new java.awt.Point(startX - 2, startY));
        this.direction = Direction.RIGHT;
        this.previousDirection = Direction.RIGHT;
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (snakeParts.isEmpty()) {
            return;
        }
        
        // Save the current direction as previous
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
        
        // Insert new head at the beginning of the list
        snakeParts.add(0, newHead);
        
        // Remove the last segment (tail)
        snakeParts.remove(snakeParts.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        if (snakeParts.isEmpty()) {
            return;
        }
        
        // Get the position of the tail
        java.awt.Point tail = snakeParts.get(snakeParts.size() - 1);
        
        // Add a new segment at the tail position
        snakeParts.add(tail);
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return The head position as a Point
     */
    public java.awt.Point getHead() {
        if (snakeParts.isEmpty()) {
            return null;
        }
        return snakeParts.get(0);
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return The current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Sets the direction of the snake.
     * Prevents 180-degree turns (can't reverse direction directly).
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
     * Gets all parts of the snake.
     *
     * @return A list of Points representing each part of the snake
     */
    public java.util.List<java.awt.Point> getParts() {
        return new java.util.ArrayList<>(snakeParts);
    }
}