/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It defines the boundaries of the game area and provides methods to check for collisions.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the given position is within the boundaries of the map.
     *
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if the snake has collided with the walls of the map.
     * Collision occurs when the snake's head goes outside the map boundaries.
     *
     * @param snake The snake to check for collision
     * @return true if collision with wall occurred, false otherwise
     */
    public boolean checkWallCollision(Snake snake) {
        java.awt.Point head = snake.getHead();
        return !isInBounds(head);
    }
    
    /**
     * Checks if the snake has collided with itself.
     * Collision occurs when the head touches any part of the body.
     *
     * @param snake The snake to check for collision
     * @return true if collision with self occurred, false otherwise
     */
    public boolean checkSelfCollision(Snake snake) {
        return snake.checkSelfCollision();
    }
    
    /**
     * Checks if there is a snake segment at the given position.
     * This is used to ensure food doesn't spawn on top of the snake.
     *
     * @param position The position to check
     * @return true if there is a snake segment at the position, false otherwise
     */
    public boolean isSnakeAtPosition(java.awt.Point position) {
        // This method requires access to snake segments which isn't directly available
        // In a real implementation, we'd need a way to pass snake data to this method
        // For now, we'll leave this unimplemented as per the design constraints
        // The actual implementation would iterate through snake segments
        return false;
    }
    
    /**
     * Checks for any collision (wall or self) for the given snake.
     * This method combines wall collision and self collision checks.
     *
     * @param snake The snake to check for collisions
     * @return true if any collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        return checkWallCollision(snake) || checkSelfCollision(snake);
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width of the game map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the game map
     */
    public int getHeight() {
        return this.height;
    }
}