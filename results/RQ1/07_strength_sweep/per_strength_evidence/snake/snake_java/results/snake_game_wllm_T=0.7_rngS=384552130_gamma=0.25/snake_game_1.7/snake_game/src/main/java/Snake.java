/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<Point> segments;
    
    /** The current direction of the snake movement */
    private Direction direction;
    
    /** The next direction the snake should take */
    private Direction nextDirection;
    
    /**
     * Default constructor for Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        
        // Initialize snake with 3 segments at the center of the map
        int startX = 10;
        int startY = 10;
        segments.add(new Point(startX, startY));
        segments.add(new Point(startX - 1, startY));
        segments.add(new Point(startX - 2, startY));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get the head position
        Point head = segments.get(0);
        
        // Calculate new head position based on direction
        Point newHead = new Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y -= 1;
                break;
            case DOWN:
                newHead.y += 1;
                break;
            case LEFT:
                newHead.x -= 1;
                break;
            case RIGHT:
                newHead.x += 1;
                break;
        }
        
        // Add new head position
        segments.add(0, newHead);
        
        // Remove tail segment (unless growing)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position
        Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(new Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return the head position as a Point
     */
    public Point getHead() {
        return segments.get(0);
    }
    
    /**
     * Gets all segments of the snake.
     *
     * @return the list of snake segments
     */
    public java.util.List<Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite to current direction).
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.nextDirection = direction;
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if snake collides with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        Point head = getHead();
        // Check if head collides with any body segment
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Point class represents a coordinate point in the game grid.
 */
class Point {
    /** X coordinate */
    public int x;
    
    /** Y coordinate */
    public int y;
    
    /**
     * Constructs a new Point with given coordinates.
     *
     * @param x x coordinate
     * @param y y coordinate
     */
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Compares this point with another object for equality.
     *
     * @param obj the object to compare with
     * @return true if points are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Point point = (Point) obj;
        return x == point.x && y == point.y;
    }
    
    /**
     * Returns hash code value for the point.
     *
     * @return hash code value
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }
}

/**
 * Direction enum represents possible directions of snake movement.
 */
enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
}