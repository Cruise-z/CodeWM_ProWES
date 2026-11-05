/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** Width of the game map */
    private final int width;
    
    /** Height of the game map */
    private final int height;
    
    /**
     * Constructor initializes the game map with specified dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Default constructor initializes the game map with standard dimensions.
     */
    public Map() {
        this(20, 20); // Default map size
    }
    
    /**
     * Checks if the given position collides with the map boundaries.
     *
     * @param position the position to check for collision
     * @return true if collision detected with map boundaries, false otherwise
     */
    public boolean checkCollision(Position position) {
        return position.x < 0 || position.x >= width || 
               position.y < 0 || position.y >= height;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Position class to represent coordinates in the game map.
     */
    public static class Position {
        /** X coordinate */
        public final int x;
        
        /** Y coordinate */
        public final int y;
        
        /**
         * Constructor for Position.
         *
         * @param x the x coordinate
         * @param y the y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks equality of two positions.
         *
         * @param obj the object to compare with
         * @return true if equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /**
         * Generates hash code for the position.
         *
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return 31 * x + y;
        }
    }
}