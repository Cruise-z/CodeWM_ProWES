/**
 * Snake represents the player-controlled snake in the game.
 * It handles movement, growth, and provides access to the snake's head position.
 */
public class Snake {
    private int[] head;
    private int[] tail;
    private int length;
    
    /**
     * Constructs a new Snake with initial position at (0, 0) and length 1.
     */
    public Snake() {
        this.head = new int[]{0, 0};
        this.tail = new int[]{0, 0};
        this.length = 1;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * For simplicity, we assume the snake moves right initially.
     */
    public void move() {
        // Move head one step to the right (simplified movement)
        head[0] += 1;
    }
    
    /**
     * Increases the snake's length by one unit.
     * In a real implementation, this would involve adding a new segment.
     */
    public void grow() {
        length++;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return an array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return head;
    }
}