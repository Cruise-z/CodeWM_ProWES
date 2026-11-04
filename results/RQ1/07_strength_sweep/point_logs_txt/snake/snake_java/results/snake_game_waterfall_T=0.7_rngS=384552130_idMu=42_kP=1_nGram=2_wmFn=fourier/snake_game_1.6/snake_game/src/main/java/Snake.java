/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and collision detection with itself.
 */
public class Snake {
    /** The body segments of the snake, represented as coordinates */
    private java.util.List<java.awt.Point> body;
    
    /** The direction in which the snake is currently moving */
    private Direction direction;
    
    /** The default starting position of the snake */
    private static final java.awt.Point DEFAULT_START_POSITION = new java.awt.Point(10, 10);
    
    /** The default starting direction of the snake */
    private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = DEFAULT_DIRECTION;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     * Clears the body and sets it back to the default starting position.
     */
    public void reset() {
        body.clear();
        body.add(DEFAULT_START_POSITION);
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
        
        // Add new head position at the beginning of the body
        body.add(0, newHead);
        
        // Remove the last segment (tail)
        body.remove(body.size() - 1);
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the position of the tail
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(tail);
    }

    /**
     * Checks if the snake has collided with itself.
     * Collision occurs when the snake's head occupies the same position as any of its body segments.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean hasCollidedWithSelf() {
        if (body.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = body.get(0);
        
        // Check if head collides with any body segment except the head itself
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
     * Sets the direction of the snake.
     * Prevents the snake from reversing directly into itself.
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent reversing directly into itself
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.direction = direction;
    }

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}