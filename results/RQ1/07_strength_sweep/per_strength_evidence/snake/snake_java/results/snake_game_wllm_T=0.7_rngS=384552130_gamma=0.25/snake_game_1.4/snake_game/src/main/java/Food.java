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
     * Initializes the food with default values.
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
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, which typically means removing it or moving it.
     * In this simple implementation, we just generate new food.
     * 
     * @param map the game map
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the food position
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
         * Checks if this position equals another position.
         *
         * @param obj the object to compare with
         * @return true if positions are equal, false otherwise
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
         * Generates a hash code for this position.
         *
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}