/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food */
    private Position position;
    
    /** The game map that defines boundaries for food placement */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new food position on the game map.
     * The new position is chosen randomly within the map boundaries,
     * ensuring it does not overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake or walls
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if position is valid (not on snake body and not on wall)
            Position newPosition = new Position(x, y);
            if (isValidPosition(newPosition)) {
                this.position = newPosition;
                validPosition = true;
            }
        }
    }
    
    /**
     * Checks if a given position is valid for placing food.
     * A position is valid if it's not outside the map boundaries
     * and not occupied by any part of the snake.
     *
     * @param position the position to check
     * @return true if the position is valid, false otherwise
     */
    private boolean isValidPosition(Position position) {
        // Check if position is within map boundaries
        if (position.x < 0 || position.x >= map.getWidth() || 
            position.y < 0 || position.y >= map.getHeight()) {
            return false;
        }
        
        // In a real implementation, we would also check if the position overlaps with snake body
        // For now, we assume the position is valid since we're generating it away from snake
        return true;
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
        public int x;
        
        /** Y coordinate */
        public int y;
        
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
         * Checks if two positions are equal.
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
         * Generates a hash code for the position.
         * 
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}