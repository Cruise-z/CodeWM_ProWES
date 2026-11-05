#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 */
Rules::Rules()
    : game_running_(true) {
}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    auto head_position = snake.getHeadPosition();
    if (!map.isInBounds(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    auto snake_positions = snake.getPositions();
    auto head = snake_positions.front();  // Head is first element
    
    // Skip the head when checking for self-collision
    for (size_t i = 1; i < snake_positions.size(); ++i) {
        if (snake_positions[i] == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check.
 * @return true if the snake's head is at the same position as the food, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    auto snake_head = snake.getHeadPosition();
    auto food_position = food.getPosition();
    
    return snake_head == food_position;
}

/**
 * @brief Updates the game state based on the current snake position and food status.
 * 
 * This method handles the logic for snake growth when food is consumed
 * and potentially other state changes.
 * 
 * @param snake The snake whose state may change.
 * @param food The food that may have been consumed.
 * @param map The game map for boundary checking.
 * @return true if the game state was updated successfully, false otherwise.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collision first
    if (checkCollision(snake, map)) {
        game_running_ = false;
        return false;
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
    
    return true;
}