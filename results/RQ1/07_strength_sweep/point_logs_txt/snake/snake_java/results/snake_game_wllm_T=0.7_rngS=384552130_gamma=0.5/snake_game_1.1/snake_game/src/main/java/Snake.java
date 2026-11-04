/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The body parts of the snake represented as a list of coordinates */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The initial direction of the snake */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = INITIAL_DIRECTION;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     * Sets the snake's position to the center of the map and resets its length.
     */
    public void reset() {
        body.clear();
        // Initialize snake body at the center of the map
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(startX - i, startY));
        }
        this.direction = INITIAL_DIRECTION;
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        
        // Calculate new head position based on direction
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
        body.add(0, newHead);
        
        // Remove the tail (last element)
        body.remove(body.size() - 1);
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail
        body.add(new java.awt.Point(tail.x, tail.y));
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite to current direction).
     *
     * @param direction The new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }

    /**
     * Gets the head position of the snake.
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
     * Gets the current body segments of the snake.
     *
     * @return A copy of the body list
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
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
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}