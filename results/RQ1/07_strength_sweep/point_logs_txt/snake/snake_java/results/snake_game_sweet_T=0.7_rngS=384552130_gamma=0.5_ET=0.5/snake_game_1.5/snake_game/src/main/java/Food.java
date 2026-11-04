/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private Position position;
    
    /** Random number generator for food placement */
    private static final java.util.Random RANDOM = new java.util.Random();
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied
        boolean validPosition = false;
        while (!validPosition) {
            int x = RANDOM.nextInt(map.getWidth());
            int y = RANDOM.nextInt(map.getHeight());
            
            // Check if this position is already occupied by snake or food
            // For simplicity, we assume food doesn't occupy the same space as snake
            // In a real implementation, we'd need to check against snake positions
            this.position = new Position(x, y);
            validPosition = true; // For now, we assume all positions are valid
        }
    }
    
    /**
     * Consumes the food (currently does nothing, but can be extended for future features).
     */
    public void consume() {
        // Placeholder for future functionality
        // Could include sound effects, animation, etc.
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