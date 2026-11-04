/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of body parts of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The direction the snake will move next */
    private Direction nextDirection;
    
    /** The size of the snake's body */
    private static final int INITIAL_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     * This includes resetting its position, direction, and size.
     */
    public void reset() {
        body.clear();
        
        // Initialize snake at the default starting position
        java.awt.Point head = new java.awt.Point(INITIAL_POSITION.x, INITIAL_POSITION.y);
        
        // Add body parts to the snake
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(head.x - i, head.y));
        }
        
        // Set initial direction
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * This method updates the position of each body part according to the movement logic.
     */
    public void move() {
        // Update direction to next direction
        direction = nextDirection;
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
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
        
        // Add new head position to the front of the body list
        body.add(0, newHead);
        
        // Remove the tail (last element) to simulate movement
        body.remove(body.size() - 1);
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }

    /**
     * Gets the head of the snake.
     * The head is the first element in the body list.
     *
     * @return the head of the snake as a Point
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Sets the next direction for the snake.
     * This will be applied during the next move operation.
     *
     * @param direction the new direction for the snake
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.nextDirection = direction;
        }
    }

    /**
     * Gets the body parts of the snake.
     *
     * @return a copy of the snake's body parts as a List of Points
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}