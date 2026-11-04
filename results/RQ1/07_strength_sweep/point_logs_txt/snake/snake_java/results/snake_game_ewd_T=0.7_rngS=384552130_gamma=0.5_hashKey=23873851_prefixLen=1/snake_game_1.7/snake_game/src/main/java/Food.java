/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default constructor initializes the food with a default position */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new food position on the game map.
     * The new position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position until we find one not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if this position is not occupied by the snake
            validPosition = true;
            
            // Check against snake head
            if (map.getSnake().getHead().equals(new Position(x, y))) {
                validPosition = false;
            }
            
            // Check against snake body
            if (validPosition) {
                for (Position segment : map.getSnake().getBody()) {
                    if (segment.equals(new Position(x, y))) {
                        validPosition = false;
                        break;
                    }
                }
            }
            
            // If position is valid, set it
            if (validPosition) {
                this.position = new Position(x, y);
            }
        }
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a more complex implementation, this might trigger additional logic
        // For now, we simply mark the food as consumed by generating a new position
        // Note: This requires passing the map to generate a new valid position
        // Since we don't have access to map here, we'll leave it as is
        // In practice, this would be called after calling generate() with the map
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The food position
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Inner class to represent a position on the game map.
     */
    public static class Position {
        /** X coordinate of the position */
        public int x;
        
        /** Y coordinate of the position */
        public int y;
        
        /** Constructor to create a new position */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /** Override equals method to compare positions */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /** Override hashCode method */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}