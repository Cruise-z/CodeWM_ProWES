/**
 * Food represents the item that the snake can consume to grow and increase score.
 * It handles generation of food at random positions on the game map.
 */
public class Food {
    // Position of the food on the game map
    private Position position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The position is chosen randomly, ensuring it doesn't overlap with the snake.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Create position object
            Position newPosition = new Position(x, y);
            
            // Check if this position is already occupied by the snake
            if (!isSnakeOccupied(newPosition, map)) {
                this.position = newPosition;
                validPosition = true;
            }
        }
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position The position to check
     * @param map The game map containing snake information
     * @return true if the position is occupied by the snake, false otherwise
     */
    private boolean isSnakeOccupied(Position position, Map map) {
        // Check if the position matches the snake's head
        if (position.equals(map.getSnake().getHeadPosition())) {
            return true;
        }
        
        // Check if the position matches any body segment
        for (Position segment : map.getSnake().getBody()) {
            if (position.equals(segment)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Returns the current position of the food.
     *
     * @return Position object representing the food's location
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Inner class representing a coordinate position on the game map.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}