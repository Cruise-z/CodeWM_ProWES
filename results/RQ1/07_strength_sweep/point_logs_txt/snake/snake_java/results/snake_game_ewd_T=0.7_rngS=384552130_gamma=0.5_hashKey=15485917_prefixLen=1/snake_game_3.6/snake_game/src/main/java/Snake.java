/**
 * Snake class represents the player's snake in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The list of body segments representing the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The direction the snake will move next */
    private Direction nextDirection;
    
    /** The size of the snake's body segments */
    private static final int SEGMENT_SIZE = 20;

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default starting position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        
        // Initialize with three segments
        body.add(new java.awt.Point(100, 100));
        body.add(new java.awt.Point(80, 100));
        body.add(new java.awt.Point(60, 100));
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y -= SEGMENT_SIZE;
                break;
            case DOWN:
                newHead.y += SEGMENT_SIZE;
                break;
            case LEFT:
                newHead.x -= SEGMENT_SIZE;
                break;
            case RIGHT:
                newHead.x += SEGMENT_SIZE;
                break;
        }
        
        // Add new head position at the beginning
        body.add(0, newHead);
        
        // Remove the tail segment (last element)
        body.remove(body.size() - 1);
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the tail position (last segment)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return the head position as a Point object
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the current body segments of the snake.
     *
     * @return the list of body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Sets the next direction for the snake.
     * This will be applied during the next move operation.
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

    /**
     * Resets the snake to its initial state.
     * This method clears the body and resets to the default starting position.
     */
    public void reset() {
        body.clear();
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
        
        // Reinitialize with three segments
        body.add(new java.awt.Point(100, 100));
        body.add(new java.awt.Point(80, 100));
        body.add(new java.awt.Point(60, 100));
    }
}