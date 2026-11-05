/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default snake initial length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of the snake (0: up, 1: right, 2: down, 3: left)
    private int direction;

    /**
     * Constructor initializes the snake with default values.
     * The snake starts at the center of the map, facing right.
     */
    public Snake() {
        this.body = new int[INITIAL_LENGTH][2];
        this.direction = 1; // Start facing right
        
        // Initialize snake body at center of map (assuming map size is large enough)
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i;  // X coordinate decreases for initial body segments
            body[i][1] = startY;      // Y coordinate remains same
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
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
        
        // Shift all body segments to the right (move each segment to where previous segment was)
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Place new head at calculated position
        body[0][0] = newHeadX;
        body[0][1] = newHeadY;
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create new array with increased size
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the end (tail)
        // The new segment is placed at the same position as the old tail
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace old body with new one
        this.body = newBody;
    }

    /**
     * Gets the head position of the snake.
     * 
     * @return An array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }

    /**
     * Sets the direction of the snake movement.
     * 
     * @param direction New direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }

    /**
     * Gets the current direction of the snake.
     * 
     * @return Current direction (0: up, 1: right, 2: down, 3: left)
     */
    public int getDirection() {
        return this.direction;
    }

    /**
     * Gets the entire body of the snake.
     * 
     * @return Array of body segments with their coordinates
     */
    public int[][] getBody() {
        return this.body.clone();
    }
}