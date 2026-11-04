/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial position of the snake head
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments (represented as coordinates)
    private java.util.List<int[]> body;
    
    // Direction of snake movement (default right)
    private Direction direction;

    /**
     * Constructor initializes the snake with a default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.body.add(new int[]{INITIAL_X, INITIAL_Y});
        this.direction = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
     */
    public void move() {
        // Get the current head position
        int[] head = body.get(0);
        int[] newHead = new int[2];
        
        // Calculate new head position based on direction
        switch (direction) {
            case UP:
                newHead[0] = head[0];
                newHead[1] = head[1] - 1;
                break;
            case DOWN:
                newHead[0] = head[0];
                newHead[1] = head[1] + 1;
                break;
            case LEFT:
                newHead[0] = head[0] - 1;
                newHead[1] = head[1];
                break;
            case RIGHT:
                newHead[0] = head[0] + 1;
                newHead[1] = head[1];
                break;
        }
        
        // Add new head position to beginning of body
        body.add(0, newHead);
        
        // Remove tail segment to maintain length (unless growing)
        body.remove(body.size() - 1);
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail)
        int[] tail = body.get(body.size() - 1);
        
        // Add new segment at the same position as the tail
        body.add(new int[]{tail[0], tail[1]});
    }

    /**
     * Gets the head position of the snake.
     *
     * @return array containing x and y coordinates of the snake's head
     */
    public int[] getHead() {
        return body.get(0);
    }

    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction for the snake
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction of the snake
     */
    public Direction getDirection() {
        return this.direction;
    }

    /**
     * Gets all segments of the snake body.
     *
     * @return list of coordinate arrays representing each segment
     */
    public java.util.List<int[]> getBody() {
        return new java.util.ArrayList<>(this.body);
    }
}

/**
 * Enum representing possible directions for snake movement.
 */
enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
}