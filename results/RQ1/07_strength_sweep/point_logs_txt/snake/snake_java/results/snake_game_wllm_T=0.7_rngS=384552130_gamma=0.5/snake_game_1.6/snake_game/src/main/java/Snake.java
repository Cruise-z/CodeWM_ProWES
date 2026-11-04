/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    // Snake body represented as a list of positions
    private java.util.List<Position> snakeBody;
    
    // Current direction of the snake
    private Direction direction;
    
    // Game boundaries
    private int gameWidth;
    private int gameHeight;
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with a given length and game boundaries.
     *
     * @param initialLength The initial length of the snake
     * @param width         The width of the game map
     * @param height        The height of the game map
     */
    public Snake(int initialLength, int width, int height) {
        this.gameWidth = width;
        this.gameHeight = height;
        this.snakeBody = new java.util.ArrayList<>();
        
        // Initialize snake at the center of the map
        int startX = width / 2;
        int startY = height / 2;
        
        // Create snake body segments
        for (int i = 0; i < initialLength; i++) {
            snakeBody.add(new Position(startX, startY + i));
        }
        
        // Set initial direction to up
        this.direction = Direction.UP;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (snakeBody.isEmpty()) {
            return;
        }
        
        // Get the current head position
        Position head = snakeBody.get(0);
        
        // Calculate new head position based on direction
        Position newHead = new Position(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
        }
        
        // Add new head position to the beginning of the body
        snakeBody.add(0, newHead);
        
        // Remove the tail (last element) to maintain snake length
        snakeBody.remove(snakeBody.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (snakeBody.isEmpty()) {
            return;
        }
        
        // Get the tail position
        Position tail = snakeBody.get(snakeBody.size() - 1);
        
        // Add new segment at the tail position
        snakeBody.add(tail);
    }
    
    /**
     * Sets the direction of the snake.
     *
     * @param direction The new direction for the snake
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.direction = direction;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return The position of the snake's head
     */
    public Position getHeadPosition() {
        if (snakeBody.isEmpty()) {
            return null;
        }
        return snakeBody.get(0);
    }
    
    /**
     * Gets the entire snake body positions.
     *
     * @return A list of positions representing the snake body
     */
    public java.util.List<Position> getSnakeBody() {
        return new java.util.ArrayList<>(snakeBody);
    }
}