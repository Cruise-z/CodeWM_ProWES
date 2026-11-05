/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of snake body parts */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The direction the snake will move next */
    private Direction nextDirection;
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        // Initialize snake body with a single segment at the center
        this.body = new java.util.ArrayList<>();
        this.body.add(new java.awt.Point(10, 10));
        
        // Set initial direction
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each body segment based on the previous segment's position.
     */
    public void move() {
        // Update direction
        this.direction = this.nextDirection;
        
        // Get the current head position
        java.awt.Point head = this.body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (this.direction) {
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
        
        // Add new head position to the beginning of the body list
        this.body.add(0, newHead);
        
        // Remove the tail segment (last element) to simulate movement
        this.body.remove(this.body.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the current tail position
        java.awt.Point tail = this.body.get(this.body.size() - 1);
        
        // Add a new segment at the tail position
        this.body.add(tail);
    }
    
    /**
     * Gets the head of the snake.
     * 
     * @return The head position as a Point object
     */
    public java.awt.Point getHead() {
        return this.body.get(0);
    }
    
    /**
     * Sets the direction for the snake to move next.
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
}