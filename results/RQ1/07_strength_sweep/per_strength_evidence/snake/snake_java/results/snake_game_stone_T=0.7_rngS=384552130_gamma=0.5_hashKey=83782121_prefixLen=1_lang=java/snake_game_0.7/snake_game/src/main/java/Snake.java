/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    // Default snake properties
    private static final int INITIAL_LENGTH = 3;
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    private int length;
    private int directionX;
    private int directionY;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new int[100][2]; // Assuming maximum 100 segments
        this.length = INITIAL_LENGTH;
        this.directionX = 1;
        this.directionY = 0;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     * Places the snake at the initial position and sets its direction.
     */
    public void reset() {
        // Initialize snake body segments
        for (int i = 0; i < length; i++) {
            body[i][0] = INITIAL_X - i;
            body[i][1] = INITIAL_Y;
        }
        
        // Reset direction
        this.directionX = 1;
        this.directionY = 0;
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Move body segments (from tail to head)
        for (int i = length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move head
        body[0][0] += directionX;
        body[0][1] += directionY;
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * Increases the snake's length by one.
     */
    public void grow() {
        // Increase length
        length++;
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly backwards).
     *
     * @param newX New X direction (-1, 0, or 1)
     * @param newY New Y direction (-1, 0, or 1)
     */
    public void changeDirection(int newX, int newY) {
        // Prevent 180-degree turns
        if ((newX != 0 && directionX == 0) || (newY != 0 && directionY == 0)) {
            this.directionX = newX;
            this.directionY = newY;
        }
    }

    /**
     * Checks if the snake's head collides with the given food.
     *
     * @param food The food object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean headCollidesWith(Food food) {
        int headX = body[0][0];
        int headY = body[0][1];
        int foodX = food.getX();
        int foodY = food.getY();
        
        return (headX == foodX && headY == foodY);
    }

    /**
     * Gets the x-coordinate of the snake's head.
     *
     * @return x-coordinate of the snake's head
     */
    public int getHeadX() {
        return body[0][0];
    }

    /**
     * Gets the y-coordinate of the snake's head.
     *
     * @return y-coordinate of the snake's head
     */
    public int getHeadY() {
        return body[0][1];
    }

    /**
     * Gets the current length of the snake.
     *
     * @return the length of the snake
     */
    public int getLength() {
        return length;
    }
}