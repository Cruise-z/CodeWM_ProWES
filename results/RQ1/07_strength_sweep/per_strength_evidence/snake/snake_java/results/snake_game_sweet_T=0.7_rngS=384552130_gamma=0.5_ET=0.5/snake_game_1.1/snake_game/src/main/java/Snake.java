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
     * Default constructor for Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        
        // Initialize snake with 3 segments at the center of the map
        int startX = 10;
        int startY = 10;
        segments.add(new java.awt.Point(startX, startY));
        segments.add(new java.awt.Point(startX - 1, startY));
        segments.add(new java.awt.Point(startX - 2, startY));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the positions of all segments based on the direction.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get the current head position
        java.awt.Point head = segments.get(0);
        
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
        segments.add(0, newHead);
        
        // Remove tail segment (unless snake grows)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head segment of the snake.
     *
     * @return The head segment as a Point
     */
    public java.awt.Point getHead() {
        return segments.get(0);
    }
    
    /**
     * Gets the list of all snake segments.
     *
     * @return The list of segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
    
    /**
     * Sets the direction for the snake to move next.
     * Prevents 180-degree turns.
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
        
        this.nextDirection = direction;
    }
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}