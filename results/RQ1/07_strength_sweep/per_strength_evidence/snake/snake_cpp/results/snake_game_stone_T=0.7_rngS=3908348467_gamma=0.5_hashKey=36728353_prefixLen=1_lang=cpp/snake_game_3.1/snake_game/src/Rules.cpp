#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Construct a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
    // No initialization required for this implementation
}

/**
 * @brief Check if the snake has collided with the map boundaries or itself.
 * 
 * Determines whether the snake's head position is outside the map boundaries
 * or collides with any part of the snake's body.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map boundaries.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Point head = snake.getPosition();
    
    // Check if head is outside map boundaries
    if (head.x < 0 || head.x >= map.getWidth() || 
        head.y < 0 || head.y >= map.getHeight()) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    const std::vector<Point>& body = snake.getBody();
    for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
        if (head.x == body[i].x && head.y == body[i].y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The snake entity.
 * @param food The food entity.
 * @return true if food was consumed, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Point head = snake.getPosition();
    Point food_pos = food.getPosition();
    
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Update the game state based on current conditions.
 * 
 * This method handles the logic for updating the game state after each move,
 * including growing the snake when food is consumed and checking for game over conditions.
 * 
 * @param snake The snake entity to update.
 * @param food The food entity to update.
 * @param map The game map.
 * @return true if the game should continue, false if the game is over.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(map);
    }
    
    // Game continues
    return true;
}