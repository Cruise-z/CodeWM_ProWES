/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food at random positions and consumption when eaten.
 */
public class Food {
    // Position of the food on the game map
    private Position position;
    
    /**
     * Generates new food at a random position on the map.
     * Ensures the new position does not collide with the snake's body.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a full implementation, this would find a random valid position
        // For now, we'll set a simple default position
        this.position = new Position(5, 5);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * This method could be extended to handle special food types or effects.
     */
    public void consume() {
        // Mark food as consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position object representing the food coordinates, or null if consumed
     */
    public Position getPosition() {
        return this.position;
    }
    
    /**
     * Inner class representing a coordinate position on the game map.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        /**
         * Constructor for creating a position with specified coordinates.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks equality between two positions.
         *
         * @param obj Object to compare with
         * @return true if both positions have the same coordinates, false otherwise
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
         * Generates a hash code based on the position coordinates.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}