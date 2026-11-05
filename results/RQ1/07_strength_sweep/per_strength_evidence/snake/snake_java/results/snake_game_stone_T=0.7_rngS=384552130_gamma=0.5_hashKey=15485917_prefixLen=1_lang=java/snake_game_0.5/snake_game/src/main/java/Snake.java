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
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        // Initialize snake with a single segment at the center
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
        
        // Get the current head position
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
        
        // Add new head position
        segments.add(0, newHead);
        
        // Remove tail segment (unless growing)
        segments.remove(segments.size() - 1);
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail)
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the same position as the tail
        segments.add(new java.awt.Point(tail.x, tail.y));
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
     * Sets the direction for the next move.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction The new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.nextDirection = direction;
        }
    }

    /**
     * Gets all segments of the snake.
     *
     * @return A list of Points representing each segment
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
}