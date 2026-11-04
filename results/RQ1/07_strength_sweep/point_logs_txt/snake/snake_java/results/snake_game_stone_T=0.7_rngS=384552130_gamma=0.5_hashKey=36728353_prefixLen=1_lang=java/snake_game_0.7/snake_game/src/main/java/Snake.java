/**
 * Snake represents the player's snake in the game.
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
     * Initializes the snake with a default length and position.
     * The snake starts at the center of the map facing right.
     */
    public Snake() {
        this.body = new int[DEFAULT_LENGTH][2];
        this.direction = 1; // Start moving right
        
        // Initialize snake body segments
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body[i][0] = INITIAL_X - i; // X coordinate decreases as we go back
            body[i][1] = INITIAL_Y;     // Y coordinate stays the same
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Save the current tail position
        int[] tail = {body[body.length - 1][0], body[body.length - 1][1]};
        
        // Shift all body segments forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on current direction
        switch (direction) {
            case 0: // Up
                body[0][1]--;
                break;
            case 1: // Right
                body[0][0]++;
                break;
            case 2: // Down
                body[0][1]++;
                break;
            case 3: // Left
                body[0][0]--;
                break;
        }
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Create a new array with one additional element
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new tail segment at the same position as the old tail
        newBody[body.length][0] = body[body.length - 1][0];
        newBody[body.length][1] = body[body.length - 1][1];
        
        // Replace the body with the new larger body
        body = newBody;
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return An array containing [x, y] coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly backwards).
     *
     * @param newDirection The new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int newDirection) {
        // Prevent 180-degree turns
        if ((newDirection == 0 && direction != 2) ||
            (newDirection == 1 && direction != 3) ||
            (newDirection == 2 && direction != 0) ||
            (newDirection == 3 && direction != 1)) {
            direction = newDirection;
        }
    }

    /**
     * Gets the current body segments of the snake.
     *
     * @return A copy of the snake's body segments
     */
    public int[][] getBody() {
        // Return a deep copy to prevent external modification
        int[][] copy = new int[body.length][2];
        for (int i = 0; i < body.length; i++) {
            copy[i][0] = body[i][0];
            copy[i][1] = body[i][1];
        }
        return copy;
    }
}