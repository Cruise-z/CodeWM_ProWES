#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
    // No initialization needed for this implementation
}

/**
 * @brief Checks if the snake has collided with boundaries or itself.
 * 
 * @param snake The snake entity to check for collision.
 * @param map The game map to check boundaries against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    int snake_x = snake.getX();
    int snake_y = snake.getY();
    
    // Check if snake is out of bounds
    if (!map.isInBounds(snake_x, snake_y)) {
        return true;
    }
    
    // In this simplified version, we don't check for self-collision
    // A full implementation would check if the snake's head collides with its body
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake entity to check.
 * @param food The food entity to check against.
 * @return true if the snake's head is at the same position as the food, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    return (snake.getX() == food.getX() && snake.getY() == food.getY());
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake
 * when food is consumed or ending the game when a collision occurs.
 * 
 * @param snake Reference to the snake entity to update.
 * @param food Reference to the food entity to update.
 * @param map Reference to the map entity for boundary checks.
 * @return true if the game should continue, false if the game is over.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game over on collision
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a random position
        food.generate(map.getWidth() - 1, map.getHeight() - 1);
    }
    
    return true;  // Game continues
}