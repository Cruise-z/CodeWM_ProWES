/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides access to its body segments.
 */
public class Snake {
    // Default snake size
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private java.util.List<java.awt.Point> body;
    
    // Current direction of movement
    private Direction direction;
    
    /**
     * Constructs a new Snake with an initial body and direction.
     * The snake starts at the center of the map and moves right.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake body at center
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get current head position
        java.awt.Point head = body.get(0);
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        
        // Move head according to direction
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
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove tail segment (unless growing)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the same position as tail
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't reverse directly).
     *
     * @param direction the new direction to move
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turn
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.direction = direction;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return the head position as a Point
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
     * @return a copy of the body segments list
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake's head collides with any body segment, false otherwise
     */
    public boolean checkSelfCollision() {
        if (body.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = body.get(0);
        // Start from index 1 to avoid comparing head with itself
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
        UP, DOWN, LEFT, RIGHT
    }
}