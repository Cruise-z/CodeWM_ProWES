/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides access to the snake's head position.
 */
public class Snake {
    // Default initial position of the snake head
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Current position of the snake head
    private int x;
    private int y;
    
    // Direction the snake is moving (0=up, 1=right, 2=down, 3=left)
    private int direction;
    
    /**
     * Constructor initializes the snake at its default starting position.
     */
    public Snake() {
        this.x = INITIAL_X;
        this.y = INITIAL_Y;
        this.direction = 1; // Start moving right
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the tail follows.
     */
    public void move() {
        switch (direction) {
            case 0: // Up
                y--;
                break;
            case 1: // Right
                x++;
                break;
            case 2: // Down
                y++;
                break;
            case 3: // Left
                x--;
                break;
        }
    }
    
    /**
     * Increases the length of the snake by one segment.
     * In a real implementation, this would involve adding a new segment to the body.
     */
    public void grow() {
        // For simplicity, we're just increasing the snake's length
        // In a full implementation, this would manage the snake body segments
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return An array containing [x, y] coordinates of the snake head
     */
    public int[] getHead() {
        return new int[]{x, y};
    }
    
    /**
     * Sets the direction the snake is moving.
     *
     * @param direction The new direction (0=up, 1=right, 2=down, 3=left)
     */
    public void setDirection(int direction) {
        // Prevent 180-degree turns
        if ((this.direction == 0 && direction != 2) ||
            (this.direction == 1 && direction != 3) ||
            (this.direction == 2 && direction != 0) ||
            (this.direction == 3 && direction != 1)) {
            this.direction = direction;
        }
    }
}