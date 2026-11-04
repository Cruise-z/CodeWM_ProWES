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
 * @brief Check if the snake has collided with the map boundaries
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the map object
 * @return true if collision with boundaries occurred
 * @return false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    int snake_x = snake.getX();
    int snake_y = snake.getY();
    int map_width = map.getWidth();
    int map_height = map.getHeight();
    
    // Check if snake head is outside the map boundaries
    if (snake_x < 0 || snake_x >= map_width || snake_y < 0 || snake_y >= map_height) {
        return true;
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed the food
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if snake head is at the same position as food
 * @return false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    return (snake.getX() == food.getX() && snake.getY() == food.getY());
}

/**
 * @brief Update the game state based on current conditions
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @param map Reference to the map object
 * @return true if game should continue
 * @return false if game should end
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions with boundaries
    if (checkCollision(snake, map)) {
        return false;  // Game ends on boundary collision
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food at a random position (simplified)
        // In a real implementation, this would be more complex
        food.generate(5, 5);  // For now, place at fixed position
    }
    
    // Game continues if no collision occurred
    return true;
}