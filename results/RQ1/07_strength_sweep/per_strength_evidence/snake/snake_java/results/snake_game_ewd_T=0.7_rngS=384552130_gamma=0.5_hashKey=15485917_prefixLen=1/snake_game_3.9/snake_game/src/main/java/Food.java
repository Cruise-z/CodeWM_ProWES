/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The game map used for generating food positions */
    private Map map;
    
    /** Default food position */
    private static final Position DEFAULT_POSITION = new Position(5, 5);

    /**
     * Constructor initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
        this.map = null;
    }
    
    /**
     * Generates a new food position on the map.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        // Generate a random position that is not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if this position is not occupied by the snake
            // This is a simplified implementation - in a real game this would need 
            // to check against all snake body segments
            Position newPosition = new Position(x, y);
            validPosition = !isSnakeOccupyingPosition(newPosition);
            
            // If we have a valid position, set it
            if (validPosition) {
                this.position = newPosition;
            }
        }
    }
    
    /**
     * Checks if any part of the snake occupies the given position.
     * 
     * @param position the position to check
     * @return true if snake occupies the position, false otherwise
     */
    private boolean isSnakeOccupyingPosition(Position position) {
        // In a more complete implementation, this would check against the snake's body
        // For now, we assume no collision with snake for simplicity
        return false;
    }
    
    /**
     * Consumes the food, typically called when snake eats it.
     */
    public void consume() {
        // In a more complete implementation, this might reset or mark the food as consumed
        // For now, we just mark the position as invalid
        this.position = null;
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
     * Class representing a position on the game map.
     */
    public static class Position {
        /** X coordinate of the position */
        public final int x;
        
        /** Y coordinate of the position */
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
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}