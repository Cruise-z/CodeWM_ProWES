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
    private int[] head;
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default length and position.
     */
    public Snake() {
        this.body = new int[DEFAULT_LENGTH][2];
        this.direction = 1; // Start moving to the right
        
        // Initialize the snake body segments
        // Head position
        this.head = new int[]{5, 5};
        this.body[0] = new int[]{5, 5};
        
        // Body segments
        for (int i = 1; i < DEFAULT_LENGTH; i++) {
            this.body[i] = new int[]{5, 5 - i};
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment accordingly.
     */
    public void move() {
        // Store the previous head position
        int[] previousHead = new int[]{this.head[0], this.head[1]};
        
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
        
        // Update body segments
        for (int i = this.body.length - 1; i > 0; i--) {
            this.body[i][0] = this.body[i - 1][0];
            this.body[i][1] = this.body[i - 1][1];
        }
        
        // Update the first segment to be the new head position
        this.body[0][0] = this.head[0];
        this.body[0][1] = this.head[1];
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[this.body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < this.body.length; i++) {
            newBody[i][0] = this.body[i][0];
            newBody[i][1] = this.body[i][1];
        }
        
        // Add new segment at the tail (last element)
        int[] tail = this.body[this.body.length - 1];
        newBody[newBody.length - 1][0] = tail[0];
        newBody[newBody.length - 1][1] = tail[1];
        
        // Update body reference
        this.body = newBody;
        
        // Update head reference
        this.head = new int[]{this.body[0][0], this.body[0][1]};
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return an array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return this.head;
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from up to down).
     *
     * @param newDirection the new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int newDirection) {
        // Prevent 180-degree turns
        if ((this.direction == 0 && newDirection != 2) ||
            (this.direction == 1 && newDirection != 3) ||
            (this.direction == 2 && newDirection != 0) ||
            (this.direction == 3 && newDirection != 1)) {
            this.direction = newDirection;
        }
    }
}