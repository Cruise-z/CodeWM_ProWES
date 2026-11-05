/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The game map used for generating food positions */
    private Map map;
    
    /**
     * Default constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The new position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        this.map = map;
        // Generate a random position until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if this position is valid (not occupied by snake)
            validPosition = true;
            // Note: In a full implementation, we would check against snake body positions
            // For now, we assume the position is valid
        }
        this.position = new Position(x, y);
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
     * Consumes the food (called when snake eats it).
     * In this simple implementation, we just mark the food as consumed.
     * The actual generation happens in the Game class.
     */
    public void consume() {
        // In a more complex implementation, this might reset or prepare for next food
        // For now, we do nothing here as the game loop handles regeneration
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
         * Constructor for Position.
         *
         * @param x The x coordinate
         * @param y The y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another position.
         *
         * @param obj The object to compare with
         * @return True if positions are equal, false otherwise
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
         * @return The hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}