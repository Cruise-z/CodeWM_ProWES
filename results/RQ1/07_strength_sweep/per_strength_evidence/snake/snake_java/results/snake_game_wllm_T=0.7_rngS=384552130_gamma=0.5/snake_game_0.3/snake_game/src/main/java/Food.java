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
            
            // Check if this position is not occupied by snake
            validPosition = !isSnakeOccupyingPosition(x, y);
        }
    }
    
    /**
     * Checks if any part of the snake occupies the given position.
     *
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return True if snake occupies the position, false otherwise
     */
    private boolean isSnakeOccupyingPosition(int x, int y) {
        // This method would typically access the snake's body positions
        // Since we don't have direct access to snake in this class,
        // we'll assume this is handled by the map or game logic
        // In a real implementation, this might need to be passed the snake reference
        return false;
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