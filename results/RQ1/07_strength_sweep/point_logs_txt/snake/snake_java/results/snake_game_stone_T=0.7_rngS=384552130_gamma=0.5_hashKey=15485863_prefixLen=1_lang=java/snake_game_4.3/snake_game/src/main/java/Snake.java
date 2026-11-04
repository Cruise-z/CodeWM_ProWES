/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default snake length
    private static final int DEFAULT_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current direction of the snake (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Initial snake position
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default length and position.
     */
    public Snake() {
        this.body = new int[DEFAULT_LENGTH][2];
        this.direction = 1; // Start moving to the right
        
        // Initialize the snake body segments
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body[i][0] = INITIAL_X - i;  // X coordinates
            body[i][1] = INITIAL_Y;      // Y coordinates
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Store the current head position
        int[] newHead = {body[0][0], body[0][1]};
        
        // Update head position based on direction
        switch (direction) {
            case 0: // Up
                newHead[1]--;
                break;
            case 1: // Right
                newHead[0]++;
                break;
            case 2: // Down
                newHead[1]++;
                break;
            case 3: // Left
                newHead[0]--;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i-1][0];
            body[i][1] = body[i-1][1];
        }
        
        // Set the new head position
        body[0][0] = newHead[0];
        body[0][1] = newHead[1];
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new tail segment (same as the old tail)
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the body with the new one
        this.body = newBody;
    }

    /**
     * Gets the head position of the snake.
     * 
     * @return an array containing [x, y] coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }

    /**
     * Changes the direction of the snake.
     * 
     * @param direction the new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }

    /**
     * Gets the current direction of the snake.
     * 
     * @return the direction (0: up, 1: right, 2: down, 3: left)
     */
    public int getDirection() {
        return this.direction;
    }

    /**
     * Gets the current body segments of the snake.
     * 
     * @return a 2D array where each element is [x, y] coordinate of a segment
     */
    public int[][] getBody() {
        return this.body;
    }
}