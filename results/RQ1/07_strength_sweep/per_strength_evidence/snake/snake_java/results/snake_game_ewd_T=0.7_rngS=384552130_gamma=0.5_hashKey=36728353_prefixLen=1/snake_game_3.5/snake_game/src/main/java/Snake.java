/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of snake parts (head and body segments) */
    private java.util.List<java.awt.Point> snakeParts;
    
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
        this.snakeParts = new java.util.ArrayList<>();
        // Initialize snake with 3 segments at the center of the map
        int startX = 10;
        int startY = 10;
        snakeParts.add(new java.awt.Point(startX, startY));      // Head
        snakeParts.add(new java.awt.Point(startX, startY + 1));  // Body segment 1
        snakeParts.add(new java.awt.Point(startX, startY + 2));  // Body segment 2
        
        this.direction = Direction.UP;
        this.nextDirection = Direction.UP;
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get the current head position
        java.awt.Point head = snakeParts.get(0);
        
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
        
        // Add new head position to the front
        snakeParts.add(0, newHead);
        
        // Remove the last segment (tail) to simulate movement
        snakeParts.remove(snakeParts.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the position of the last segment (tail)
        java.awt.Point tail = snakeParts.get(snakeParts.size() - 1);
        
        // Add a new segment at the same position as the tail
        snakeParts.add(tail);
    }
    
    /**
     * Sets the direction for the snake to move next.
     * Prevents 180-degree turns (can't reverse direction directly).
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
    
    /**
     * Gets the head of the snake.
     *
     * @return The head position as a Point
     */
    public java.awt.Point getHead() {
        return snakeParts.get(0);
    }
    
    /**
     * Gets the entire snake body.
     *
     * @return A list of Points representing the snake parts
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(snakeParts);
    }
}