/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It handles boundary checks, collision detection with walls, and checking if
 * a position is occupied by the snake.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Dimensions of the map
    private final int width;
    private final int height;
    
    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     * Collision occurs when the snake's head goes outside the map bounds.
     *
     * @param snake The snake to check for collision
     * @return true if collision with boundaries, false otherwise
     */
    public boolean checkBoundaryCollision(Snake snake) {
        Snake.Position head = snake.getHeadPosition();
        
        // Check if head position is outside the map boundaries
        return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
    }
    
    /**
     * Checks if the snake has collided with itself.
     * Collision occurs when the head touches any body segment.
     *
     * @param snake The snake to check for self-collision
     * @return true if self-collision detected, false otherwise
     */
    public boolean checkSelfCollision(Snake snake) {
        return snake.checkSelfCollision();
    }
    
    /**
     * Checks if a given position is occupied by the snake (either head or body).
     *
     * @param position The position to check
     * @param snake    The snake to check against
     * @return true if position is occupied by snake, false otherwise
     */
    public boolean isSnakeAtPosition(Snake.Position position, Snake snake) {
        // Check if position matches snake head
        if (position.equals(snake.getHeadPosition())) {
            return true;
        }
        
        // Check if position matches any body segment
        for (Snake.Position segment : snake.getBody()) {
            if (position.equals(segment)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given position is occupied by the snake (either head or body).
     * This is a convenience method that directly uses the snake's own methods.
     *
     * @param position The position to check
     * @param snake    The snake to check against
     * @return true if position is occupied by snake, false otherwise
     */
    public boolean isSnakeAtPosition(Position position, Snake snake) {
        return isSnakeAtPosition(position, snake);
    }
    
    /**
     * Checks for collisions between snake and map boundaries or itself.
     * This method combines boundary and self-collision checks.
     *
     * @param snake The snake to check for collisions
     * @return true if any collision detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        return checkBoundaryCollision(snake) || checkSelfCollision(snake);
    }
    
    /**
     * Gets the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Inner class representing a position in the game grid.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}