/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default snake length
    private static final int DEFAULT_LENGTH = 3;
    
    // Snake body segments - represented as coordinates
    private int[][] body;
    
    // Current direction of the snake (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Initial snake position
    private int[] head;
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with default settings.
     */
    public Snake() {
        // Initialize the snake body with default length
        this.body = new int[DEFAULT_LENGTH][2];
        
        // Initialize direction to right
        this.direction = 1;
        
        // Initialize head position at center of the map (assumed 20x20)
        this.head = new int[]{10, 10};
        
        // Initialize the body segments
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            this.body[i][0] = this.head[0] - i;
            this.body[i][1] = this.head[1];
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts the body segments accordingly.
     */
    public void move() {
        // Store the previous head position
        int[] previousHead = {this.head[0], this.head[1]};
        
        // Update head position based on direction
        switch (this.direction) {
            case 0: // Up
                this.head[1]--;
                break;
            case 1: // Right
                this.head[0]++;
                break;
            case 2: // Down
                this.head[1]++;
                break;
            case 3: // Left
                this.head[0]--;
                break;
        }
        
        // Shift body segments
        for (int i = this.body.length - 1; i > 0; i--) {
            this.body[i][0] = this.body[i - 1][0];
            this.body[i][1] = this.body[i - 1][1];
        }
        
        // Update the first segment to be the new head position
        this.body[0][0] = this.head[0];
        this.body[0][1] = this.head[1];
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment is placed at the same position as the last segment.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[this.body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < this.body.length; i++) {
            newBody[i][0] = this.body[i][0];
            newBody[i][1] = this.body[i][1];
        }
        
        // Add new segment at the tail (same position as the last segment)
        newBody[this.body.length][0] = this.body[this.body.length - 1][0];
        newBody[this.body.length][1] = this.body[this.body.length - 1][1];
        
        // Update body reference
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return an array containing the x and y coordinates of the head
     */
    public int[] getHead() {
        return this.head;
    }
    
    /**
     * Changes the direction of the snake.
     * 
     * @param direction the new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }
}