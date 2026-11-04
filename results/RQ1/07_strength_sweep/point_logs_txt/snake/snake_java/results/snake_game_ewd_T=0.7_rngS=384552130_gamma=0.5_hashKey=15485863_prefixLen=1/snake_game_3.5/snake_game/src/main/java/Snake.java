/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // The snake is represented as a list of positions (x, y coordinates)
    private java.util.List<java.awt.Point> body;
    
    // Direction of snake movement
    private Direction direction;
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default starting position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake with 3 segments at the center of the map
        int startX = 10;
        int startY = 10;
        body.add(new java.awt.Point(startX, startY));
        body.add(new java.awt.Point(startX - 1, startY));
        body.add(new java.awt.Point(startX - 2, startY));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail drops off.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get current head position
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
        
        // Remove tail (last element)
        body.remove(body.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Create new segment at the same position as tail
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     * 
     * @param direction the new direction to set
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
     * Gets the head position of the snake.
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
     * Gets the full body of the snake.
     * 
     * @return the list of body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Checks if the snake collides with itself.
     * 
     * @return true if snake collides with itself, false otherwise
     */
    public boolean collidesWithSelf() {
        if (body.size() < 2) {
            return false;
        }
        
        java.awt.Point head = body.get(0);
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}