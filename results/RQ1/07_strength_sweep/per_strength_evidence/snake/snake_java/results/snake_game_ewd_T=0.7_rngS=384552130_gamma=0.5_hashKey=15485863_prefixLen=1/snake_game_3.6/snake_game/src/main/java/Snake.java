/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // The snake is represented as a list of positions (x, y coordinates)
    private java.util.List<int[]> body;
    
    // Current direction of the snake movement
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
        body.add(new int[]{startX, startY});
        body.add(new int[]{startX - 1, startY});
        body.add(new int[]{startX - 2, startY});
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail drops off.
     */
    public void move() {
        // Get current head position
        int[] head = body.get(0);
        int[] newHead = new int[]{head[0], head[1]};
        
        // Move head based on direction
        switch (direction) {
            case UP:
                newHead[1] -= 1;
                break;
            case DOWN:
                newHead[1] += 1;
                break;
            case LEFT:
                newHead[0] -= 1;
                break;
            case RIGHT:
                newHead[0] += 1;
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
        // Get the last segment (tail)
        int[] tail = body.get(body.size() - 1);
        
        // Create new segment at the same position as tail
        int[] newSegment = {tail[0], tail[1]};
        
        // Add to the end of the body
        body.add(newSegment);
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return an array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return body.get(0);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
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
    
    /**
     * Gets the current direction of the snake.
     * 
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the entire body of the snake.
     * 
     * @return a list of positions representing the snake's body
     */
    public java.util.List<int[]> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Checks if the snake collides with itself.
     * 
     * @return true if collision detected, false otherwise
     */
    public boolean collidesWithSelf() {
        int[] head = getHead();
        // Skip checking head against itself
        for (int i = 1; i < body.size(); i++) {
            if (java.util.Arrays.equals(head, body.get(i))) {
                return true;
            }
        }
        return false;
    }
}