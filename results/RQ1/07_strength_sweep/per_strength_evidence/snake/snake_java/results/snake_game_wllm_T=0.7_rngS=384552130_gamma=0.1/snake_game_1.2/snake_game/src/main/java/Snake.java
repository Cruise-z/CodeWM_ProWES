/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial position of the snake head
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    private int length;
    private Direction direction;
    
    /**
     * Constructor initializes the snake with default values.
     * The snake starts with a single segment at the initial position.
     */
    public Snake() {
        this.body = new int[100][2]; // Assuming maximum 100 segments
        this.length = 1;
        this.direction = Direction.RIGHT;
        
        // Initialize the snake at the starting position
        body[0][0] = INITIAL_X;
        body[0][1] = INITIAL_Y;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward while the rest of the body follows.
     */
    public void move() {
        // Shift all body segments one position forward
        for (int i = length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head according to current direction
        switch (direction) {
            case UP:
                body[0][1]--;
                break;
            case DOWN:
                body[0][1]++;
                break;
            case LEFT:
                body[0][0]--;
                break;
            case RIGHT:
                body[0][0]++;
                break;
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Increase the length of the snake
        length++;
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return An array containing x and y coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Sets the direction of the snake movement.
     * 
     * @param direction The new direction to set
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
     * Enum representing the possible directions of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}