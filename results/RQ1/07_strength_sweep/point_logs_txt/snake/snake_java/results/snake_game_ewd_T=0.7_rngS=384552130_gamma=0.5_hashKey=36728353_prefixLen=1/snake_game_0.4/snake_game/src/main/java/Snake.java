/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides access to its head position.
 */
public class Snake {
    // Default snake length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments (represented as coordinates)
    private int[][] body;
    
    // Current direction of movement (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    /**
     * Constructs a new Snake with an initial body and direction.
     * The snake starts at the center of the map, facing right.
     */
    public Snake() {
        // Initialize body with default length
        this.body = new int[INITIAL_LENGTH][2];
        
        // Set initial position (center of map)
        int startX = 10;
        int startY = 10;
        
        // Initialize each segment of the snake
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i;  // X coordinate decreases for initial horizontal snake
            body[i][1] = startY;      // Y coordinate remains constant
        }
        
        // Initial direction is right
        this.direction = 1;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward while the tail follows.
     */
    public void move() {
        // Calculate new head position based on direction
        int newHeadX = body[0][0];
        int newHeadY = body[0][1];
        
        switch (direction) {
            case 0: // Up
                newHeadY--;
                break;
            case 1: // Right
                newHeadX++;
                break;
            case 2: // Down
                newHeadY++;
                break;
            case 3: // Left
                newHeadX--;
                break;
        }
        
        // Shift all body segments to the next position
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set new head position
        body[0][0] = newHeadX;
        body[0][1] = newHeadY;
    }
    
    /**
     * Increases the size of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new tail segment (same position as old tail)
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace body reference
        body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return An array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Sets the direction of the snake's movement.
     *
     * @param direction The new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int direction) {
        // Prevent 180-degree turns (can't go directly opposite)
        if ((this.direction == 0 && direction != 2) ||
            (this.direction == 1 && direction != 3) ||
            (this.direction == 2 && direction != 0) ||
            (this.direction == 3 && direction != 1)) {
            this.direction = direction;
        }
    }
}