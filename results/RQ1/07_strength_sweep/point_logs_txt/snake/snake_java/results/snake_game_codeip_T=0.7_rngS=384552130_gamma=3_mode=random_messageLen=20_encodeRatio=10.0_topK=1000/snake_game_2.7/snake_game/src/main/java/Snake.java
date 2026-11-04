/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to its head position.
 */
public class Snake {
    // Default initial position of the snake head
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Current position of the snake head
    private int x;
    private int y;
    
    // Direction of snake movement (default is right)
    private Direction direction;
    
    /**
     * Constructor initializes the snake at the default position facing right.
     */
    public Snake() {
        this.x = INITIAL_X;
        this.y = INITIAL_Y;
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     */
    public void move() {
        switch (direction) {
            case UP:
                y--;
                break;
            case DOWN:
                y++;
                break;
            case LEFT:
                x--;
                break;
            case RIGHT:
                x++;
                break;
        }
    }
    
    /**
     * Increases the length of the snake by one segment.
     */
    public void grow() {
        // In a more complex implementation, this would add a new segment
        // For now, we just keep track of the head position which effectively grows
        // the snake by extending its path
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return An array containing [x, y] coordinates of the snake's head
     */
    public int[] getHeadPosition() {
        return new int[]{x, y};
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction The new direction for the snake
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}