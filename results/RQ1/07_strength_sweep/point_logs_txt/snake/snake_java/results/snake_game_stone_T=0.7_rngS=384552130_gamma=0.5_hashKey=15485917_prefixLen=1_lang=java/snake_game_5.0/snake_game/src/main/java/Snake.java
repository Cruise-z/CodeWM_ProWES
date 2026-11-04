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
    private int length;

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Default constructor for Snake.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        this.length = 1;
        
        // Initialize snake with one segment at the center
        this.body.add(new java.awt.Point(10, 10));
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the body positions accordingly.
     */
    public void move() {
        // Update direction
        this.direction = this.nextDirection;
        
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
        
        // Remove the tail segment (unless the snake is growing)
        if (body.size() > length) {
            body.remove(body.size() - 1);
        }
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        this.length++;
    }

    /**
     * Resets the snake to its initial state.
     * Clears the body and resets to default values.
     */
    public void reset() {
        this.body.clear();
        this.body.add(new java.awt.Point(10, 10));
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        this.length = 1;
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return the head position as a Point
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }

    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if collision detected, false otherwise
     */
    public boolean hasCollision() {
        java.awt.Point head = getHead();
        // Check if head collides with any body segment
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the current length of the snake.
     *
     * @return the length of the snake
     */
    public int getLength() {
        return this.length;
    }

    /**
     * Sets the next direction for the snake.
     * Prevents 180-degree turns.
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