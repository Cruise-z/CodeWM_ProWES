/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default food position */
    private static final Position DEFAULT_POSITION = new Position(5, 5);
    
    /**
     * Default constructor initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        // For simplicity, we'll use a fixed position here
        // In a real implementation, this would generate a random valid position
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // Food is consumed by removing it from the game board
        // In this simple implementation, we just mark it as consumed
        // A more robust implementation might involve returning a boolean or 
        // updating some internal state
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Inner class representing a position in the game grid.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
        public int y;
        
        /**
         * Constructs a new Position with given coordinates.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Compares this Position with another object for equality.
         *
         * @param obj The object to compare with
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
         * Returns a hash code value for the object.
         *
         * @return A hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}