#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() = default;

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() = default;

/**
 * @brief Check if the snake has collided with boundaries or itself
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if collision occurred
 * @return false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    int snake_x = snake.getX();
    int snake_y = snake.getY();
    int map_width = map.getWidth();
    int map_height = map.getHeight();
    
    if (snake_x < 0 || snake_x >= map_width || snake_y < 0 || snake_y >= map_height) {
        return true;
    }
    
    // For this simplified version, we don't check self-collision
    // In a full implementation, we would check if snake head collides with any body segment
    return false;
}

/**
 * @brief Check if the snake has consumed the food
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed
 * @return false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    return (snake.getX() == food.getX() && snake.getY() == food.getY());
}

/**
 * @brief Update game state based on current conditions
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @param map Reference to the game map
 * @return true if game should continue
 * @return false if game should end
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        // Generate new food at a random position (simplified)
        // In a real implementation, this should be a more complex algorithm
        food.generate(5, 5);
    }
    
    return true;
}