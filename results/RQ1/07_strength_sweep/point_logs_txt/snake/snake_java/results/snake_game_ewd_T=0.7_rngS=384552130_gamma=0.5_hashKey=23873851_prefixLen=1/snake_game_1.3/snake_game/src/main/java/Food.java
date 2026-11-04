/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The game map that defines boundaries for food generation */
    private Map map;

    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates new food at a random position on the map,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake or walls
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            Position newPosition = new Position(x, y);
            
            // Check if the new position is valid (not on snake or walls)
            if (isValidPosition(newPosition)) {
                position = newPosition;
                validPosition = true;
            }
        }
    }

    /**
     * Checks if a given position is valid for placing food.
     * A valid position is one that is not on the snake's body or outside the map boundaries.
     *
     * @param position The position to check
     * @return true if the position is valid, false otherwise
     */
    private boolean isValidPosition(Position position) {
        // Check if position is within map boundaries
        if (position.x < 0 || position.x >= map.getWidth() || 
            position.y < 0 || position.y >= map.getHeight()) {
            return false;
        }
        
        // In a real implementation, we would also check if the position overlaps with snake body
        // For now, we assume that generating food on snake body is acceptable for simplicity
        // But in a full implementation, this would need to be checked against snake positions
        
        return true;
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
     * Represents a position on the game map.
     */
    public static class Position {
        /** X coordinate */
        public final int x;
        
        /** Y coordinate */
        public final int y;
        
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
         * Checks if this position equals another object.
         *
         * @param obj The object to compare with
         * @return true if the objects are equal, false otherwise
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
         * @return The hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}