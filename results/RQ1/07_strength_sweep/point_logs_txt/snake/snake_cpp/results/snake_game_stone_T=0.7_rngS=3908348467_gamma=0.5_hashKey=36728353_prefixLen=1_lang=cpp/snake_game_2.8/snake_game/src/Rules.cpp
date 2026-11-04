#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Construct a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Check if the snake has collided with itself or the map boundaries.
 * 
 * @param snake Reference to the snake entity
 * @param map Reference to the game map
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (!map.isInBounds(snake.getPosition())) {
        return true;
    }
    
    // Check if snake head collides with any body segment
    Point head_pos = snake.getPosition();
    for (const auto& segment : snake.getBody()) {
        if (segment.x == head_pos.x && segment.y == head_pos.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed the food.
 * 
 * @param snake Reference to the snake entity
 * @param food Reference to the food entity
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head is at the same position as food
    return (snake.getPosition().x == food.getPosition().x &&
            snake.getPosition().y == food.getPosition().y);
}

/**
 * @brief Update the game state based on current conditions.
 * 
 * This method handles the logic for updating the game after each move,
 * including growing the snake when food is consumed and checking for game over conditions.
 * 
 * @param snake Reference to the snake entity
 * @param food Reference to the food entity
 * @param map Reference to the game map
 * @return true if game should continue, false if game is over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collision
    if (checkCollision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map);
    }
    
    return !game_over_;
}