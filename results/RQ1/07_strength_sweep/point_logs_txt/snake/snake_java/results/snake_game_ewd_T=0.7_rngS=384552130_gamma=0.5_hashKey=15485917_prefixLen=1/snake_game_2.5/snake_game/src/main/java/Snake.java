/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of body parts of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int DEFAULT_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point DEFAULT_START_POSITION = new java.awt.Point(10, 10);

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     * This includes clearing the body and placing it at the default starting position.
     */
    public void reset() {
        body.clear();
        
        // Initialize snake body with default size
        for (int i = 0; i < DEFAULT_SIZE; i++) {
            body.add(new java.awt.Point(DEFAULT_START_POSITION.x - i, DEFAULT_START_POSITION.y));
        }
        
        // Set initial direction
        direction = Direction.RIGHT;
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
        
        // Remove the last segment (tail) to simulate movement
        body.remove(body.size() - 1);
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }

    /**
     * Gets the head of the snake.
     * 
     * @return the head position as a Point object
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }

    /**
     * Gets the current direction of the snake.
     * 
     * @return the direction enum value
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Sets the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     * 
     * @param direction the new direction for the snake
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
     * Gets the entire body of the snake.
     * 
     * @return a copy of the body list
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}