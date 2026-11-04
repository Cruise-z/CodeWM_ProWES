/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    /** The body segments of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The direction the snake will move next */
    private Direction nextDirection;
    
    /** The size of the snake */
    private static final int INITIAL_SIZE = 3;

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
    }

    /**
     * Resets the snake to its initial state.
     * Sets the snake at the center of the map with initial size and direction.
     */
    public void reset() {
        body.clear();
        
        // Initialize snake at center of the map (assuming map size is 20x20)
        int centerX = 10;
        int centerY = 10;
        
        // Add initial body segments
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(centerX - i, centerY));
        }
        
        // Set initial direction
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the body positions accordingly.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y -= 1;
                break;
            case DOWN:
                newHead.y += 1;
                break;
            case LEFT:
                newHead.x -= 1;
                break;
            case RIGHT:
                newHead.x += 1;
                break;
        }
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove tail segment
        body.remove(body.size() - 1);
    }

    /**
     * Increases the size of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }

    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if collision detected, false otherwise
     */
    public boolean checkSelfCollision() {
        java.awt.Point head = getHead();
        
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
        return body.get(0);
    }

    /**
     * Sets the next direction for the snake to move.
     * Prevents 180-degree turns (can't reverse directly).
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turn
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.nextDirection = direction;
        }
    }

    /**
     * Gets the current body segments of the snake.
     *
     * @return a copy of the body segments list
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}