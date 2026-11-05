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
 * @return false if no collision
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    int snake_x = snake.getX();
    int snake_y = snake.getY();
    
    // Check boundary collision
    if (snake_x < 0 || snake_x >= map.getWidth() || 
        snake_y < 0 || snake_y >= map.getHeight()) {
        return true;
    }
    
    // For this simple implementation, we don't have self-collision detection
    // In a full implementation, this would check if snake head hits its body
    return false;
}

/**
 * @brief Check if the snake has consumed food
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed
 * @return false if no consumption occurred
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
        return false;  // Game over on collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food at a random position
        // For simplicity, placing at a fixed position
        food.generate(5, 5);
    }
    
    return true;  // Continue game
}