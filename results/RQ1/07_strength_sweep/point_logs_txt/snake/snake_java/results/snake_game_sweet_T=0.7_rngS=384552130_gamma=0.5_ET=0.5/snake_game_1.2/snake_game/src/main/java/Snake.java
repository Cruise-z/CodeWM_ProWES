/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    /** The body parts of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial size of the snake */
    private static final int INITIAL_SIZE = 3;
    
    /** The initial position of the snake's head */
    private static final java.awt.Point INITIAL_HEAD_POSITION = new java.awt.Point(10, 10);
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        reset();
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        body.clear();
        
        // Initialize the snake body with the initial head position
        java.awt.Point head = new java.awt.Point(INITIAL_HEAD_POSITION);
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(head.x - i, head.y));
        }
        
        // Reset direction
        direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake in its current direction.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head);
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
        
        // Add new head to the beginning of the body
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
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail));
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        if (body.isEmpty()) {
            return false;
        }
        
        // Get the head position
        java.awt.Point head = body.get(0);
        
        // Check if head collides with any body segment (excluding head itself)
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the current head position of the snake.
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
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction to set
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
}