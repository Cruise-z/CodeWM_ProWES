/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default position for food */
    private static final Position DEFAULT_POSITION = new Position(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food on the game map.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        // For simplicity, we'll just set it to a fixed position
        // In a real implementation, this would be randomized
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, which typically means removing it or resetting its position.
     * In this simple implementation, we just reset the position.
     */
    public void consume() {
        // In a more complex implementation, this might trigger some event
        // For now, we just reset the position
        generate(new Map());
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Inner class representing a position in the game grid.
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
         * Returns the hash code of this position.
         * 
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}