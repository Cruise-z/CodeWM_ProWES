/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of snake body parts */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int DEFAULT_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point DEFAULT_START_POSITION = new java.awt.Point(10, 10);
    
    /** The default direction the snake faces */
    private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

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
        this.direction = DEFAULT_DIRECTION;
        
        // Initialize the snake body with default size
        initializeDefaultBody();
    }
    
    /**
     * Initializes the snake body with the default size and starting position.
     */
    private void initializeDefaultBody() {
        // Clear any existing body parts
        body.clear();
        
        // Add the head
        body.add(new java.awt.Point(DEFAULT_START_POSITION));
        
        // Add the rest of the body segments
        for (int i = 1; i < DEFAULT_SIZE; i++) {
            // For simplicity, we're creating a horizontal snake facing right
            body.add(new java.awt.Point(DEFAULT_START_POSITION.x - i, DEFAULT_START_POSITION.y));
        }
    }

    /**
     * Moves the snake in its current direction.
     * The head moves forward, and the tail segment is removed.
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
        
        // Add the new head position to the front
        body.add(0, newHead);
        
        // Remove the last segment (tail)
        body.remove(body.size() - 1);
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail));
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction The new direction for the snake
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
     * Gets the head of the snake.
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
     * Gets the entire body of the snake.
     *
     * @return A list of Points representing the snake's body parts
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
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
        
        java.awt.Point head = body.get(0);
        
        // Check if head collides with any body segment except the head itself
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
}