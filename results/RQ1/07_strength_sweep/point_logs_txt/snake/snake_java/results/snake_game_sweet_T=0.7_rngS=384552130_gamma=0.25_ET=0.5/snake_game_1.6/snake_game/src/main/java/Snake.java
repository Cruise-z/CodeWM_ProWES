/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<java.awt.Point> segments;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The direction the snake will move next */
    private Direction nextDirection;
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        // Initialize snake with a single segment at the center of the map
        this.segments = new java.util.ArrayList<>();
        this.segments.add(new java.awt.Point(10, 10));
        
        // Set initial direction
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Update direction
        this.direction = this.nextDirection;
        
        // Get the head of the snake
        java.awt.Point head = segments.get(0);
        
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
        
        // Add new head position to the beginning of the list
        segments.add(0, newHead);
        
        // Remove the tail segment (last element)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the tail segment
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(tail);
    }
    
    /**
     * Gets the head segment of the snake.
     *
     * @return The head segment as a Point object
     */
    public java.awt.Point getHead() {
        return segments.get(0);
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
     * Sets the next direction for the snake to move.
     * This allows for input buffering so that the snake can change direction
     * without immediately changing direction on every frame.
     *
     * @param direction The new direction to set
     */
    public void setNextDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.nextDirection = direction;
        }
    }
    
    /**
     * Gets the list of all snake segments.
     *
     * @return A copy of the list of snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
}