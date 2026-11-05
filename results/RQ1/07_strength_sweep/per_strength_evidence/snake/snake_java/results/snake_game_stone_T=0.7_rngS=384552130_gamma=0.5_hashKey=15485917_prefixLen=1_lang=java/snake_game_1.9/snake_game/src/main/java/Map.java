/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection for the snake within the game environment.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /** The boundary of the map */
    private static final Position TOP_LEFT = new Position(0, 0);
    private static final Position BOTTOM_RIGHT = new Position(WIDTH - 1, HEIGHT - 1);
    
    /**
     * Checks if the snake collides with the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        Snake.Position head = snake.getHead();
        
        // Check boundary collision
        if (head.x < TOP_LEFT.x || head.x > BOTTOM_RIGHT.x ||
            head.y < TOP_LEFT.y || head.y > BOTTOM_RIGHT.y) {
            return true;
        }
        
        // Check self collision (skip the head when checking body segments)
        for (int i = 0; i < snake.getBody().size(); i++) {
            Snake.Position segment = snake.getBody().get(i);
            if (head.equals(segment)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Position class represents a coordinate in the game grid.
     */
    public static class Position {
        /** The x-coordinate */
        public int x;
        
        /** The y-coordinate */
        public int y;
        
        /**
         * Constructor for Position.
         *
         * @param x the x-coordinate
         * @param y the y-coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another object.
         *
         * @param obj the object to compare with
         * @return true if equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /**
         * Returns the hash code value for this position.
         *
         * @return the hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}