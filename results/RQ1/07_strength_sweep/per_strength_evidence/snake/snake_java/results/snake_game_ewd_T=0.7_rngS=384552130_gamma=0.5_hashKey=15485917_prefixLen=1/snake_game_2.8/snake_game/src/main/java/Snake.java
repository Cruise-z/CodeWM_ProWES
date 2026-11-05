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
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     * This method clears the current body and creates a new one with the initial size.
     */
    public void reset() {
        body.clear();
        
        // Initialize snake body at the center of the map
        java.awt.Point head = new java.awt.Point(INITIAL_POSITION.x, INITIAL_POSITION.y);
        
        // Add the head
        body.add(head);
        
        // Add the body segments
        for (int i = 1; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
        
        // Set initial direction
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * This method updates the snake's body positions according to the movement logic.
     */
    public void move() {
        // Update direction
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
        
        // Insert new head at the beginning of the body list
        body.add(0, newHead);
        
        // Remove the tail (last element) to simulate movement
        body.remove(body.size() - 1);
    }

    /**
     * Makes the snake grow by adding a new segment at its tail.
     * This method is called when the snake consumes food.
     */
    public void grow() {
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(tail);
    }

    /**
     * Gets the head of the snake.
     * 
     * @return the head of the snake as a Point object
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the current body of the snake.
     * 
     * @return the body of the snake as a List of Points
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }

    /**
     * Sets the next direction for the snake.
     * This allows for input buffering to prevent immediate 180-degree turns.
     * 
     * @param direction the new direction for the snake
     */
    public void setNextDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.nextDirection = direction;
        }
    }
}