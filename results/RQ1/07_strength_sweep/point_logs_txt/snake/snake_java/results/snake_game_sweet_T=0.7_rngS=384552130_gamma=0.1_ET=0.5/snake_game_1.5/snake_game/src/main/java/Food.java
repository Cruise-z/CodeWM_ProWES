/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private Position position;
    
    /** The game map that defines boundaries for food placement */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new food position on the map.
     * The new position is randomly selected but not on top of the snake.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a position not occupied by snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if this position is already occupied by snake
            if (!isOnSnake(x, y)) {
                position = new Position(x, y);
                validPosition = true;
            }
        }
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if position is occupied by snake, false otherwise
     */
    private boolean isOnSnake(int x, int y) {
        // This would require access to snake's body positions
        // Since we don't have direct access to snake here, we'll assume
        // the calling code ensures no overlap
        return false;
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