#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <stdexcept>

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
 * Determines whether the snake's head position is outside the map boundaries
 * or collides with any of its own body segments.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return true If a collision occurred
 * @return false If no collision occurred
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    Position head_position = snake.get_position();
    if (!map.is_valid_position(head_position)) {
        return true;
    }
    
    // Check self collision (skip the head segment)
    std::vector<Position> body = snake.get_body();
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i].x == head_position.x && body[i].y == head_position.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed food
 * 
 * Determines whether the snake's head is currently positioned at the same
 * location as the food item.
 * 
 * @param snake The snake to check for food consumption
 * @param food The food item to check against
 * @return true If the snake has consumed the food
 * @return false If the snake has not consumed the food
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    Position snake_head = snake.get_position();
    Position food_position = food.get_position();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Update game state based on current conditions
 * 
 * Applies all necessary state transitions for the current game tick,
 * including updating snake length when food is consumed and checking
 * for game over conditions.
 * 
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param map The game map (used for collision checks)
 * @return true If the game should continue
 * @return false If the game has ended
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        return false; // Game over on collision
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate();
    }
    
    return true; // Continue game
}