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
    
    // For simplicity in this basic implementation, 
    // we don't check self-collision
    // In a full implementation, this would check if snake head
    // collides with any part of snake body
    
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
 * This method handles state transitions such as:
 * - Snake growth after eating food
 * - Game over conditions
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @param map Reference to the game map
 * @param game_over Reference to boolean indicating game state
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (checkCollision(snake, map)) {
        game_over = true;
        return;
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a random position
        // For simplicity, placing at fixed position (10, 10)
        // In a full implementation, this would be random
        food.generate(10, 10);
    }
}