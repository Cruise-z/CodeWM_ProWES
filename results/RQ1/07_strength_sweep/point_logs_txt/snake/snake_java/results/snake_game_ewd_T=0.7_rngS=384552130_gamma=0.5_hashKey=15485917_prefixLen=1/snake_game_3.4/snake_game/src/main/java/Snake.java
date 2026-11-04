/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<java.awt.Point> segments;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The direction the snake will move next */
    private Direction nextDirection;
    
    /** Default snake length */
    private static final int INITIAL_LENGTH = 3;
    
    /** Default starting position */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        initializeSegments();
    }

    /**
     * Initializes the snake segments with default positions.
     */
    private void initializeSegments() {
        segments.clear();
        java.awt.Point head = new java.awt.Point(INITIAL_POSITION.x, INITIAL_POSITION.y);
        segments.add(head);
        
        // Add body segments
        for (int i = 1; i < INITIAL_LENGTH; i++) {
            segments.add(new java.awt.Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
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
        
        // Shift all segments
        for (int i = segments.size() - 1; i > 0; i--) {
            segments.set(i, new java.awt.Point(segments.get(i - 1).x, segments.get(i - 1).y));
        }
        
        // Set new head position
        segments.set(0, newHead);
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the last segment (tail)
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add a new segment at the same position as the tail
        segments.add(new java.awt.Point(tail.x, tail.y));
    }

    /**
     * Resets the snake to its initial state.
     * Clears all segments and reinitializes with default values.
     */
    public void reset() {
        initializeSegments();
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }

    /**
     * Gets the head of the snake.
     * The head is the first segment in the list.
     *
     * @return the head position as a Point
     */
    public java.awt.Point getHead() {
        return segments.get(0);
    }

    /**
     * Gets all segments of the snake.
     *
     * @return a list of points representing each segment
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }

    /**
     * Sets the direction for the next move.
     * Prevents 180-degree turns (can't reverse directly).
     *
     * @param direction the new direction to set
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
}