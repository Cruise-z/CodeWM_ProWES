#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings for game logic.
 */
Rules::Rules() {
    // Constructor intentionally left empty as no initialization is needed
}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * Evaluates whether the snake's head position is outside the map boundaries
 * or intersects with any of its own body segments.
 * 
 * @param snake Reference to the snake entity to check
 * @param map Reference to the game map to check boundaries
 * @return True if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is outside map boundaries
    auto head_pos = snake.get_head_position();
    if (head_pos.empty()) {
        return true; // No head position means invalid state
    }
    
    std::pair<int, int> head_pair(head_pos[0], head_pos[1]);
    
    if (!map.is_within_bounds(head_pair)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake.check_self_collision()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake Reference to the snake entity to check
 * @param food Reference to the food entity to check
 * @return True if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (food.is_consumed()) {
        return false; // Already consumed
    }
    
    auto snake_head = snake.get_head_position();
    auto food_pos = food.get_position();
    
    if (snake_head.empty() || food_pos.empty()) {
        return false; // Invalid positions
    }
    
    // Compare positions
    return (snake_head[0] == food_pos[0] && snake_head[1] == food_pos[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the rules to determine what happens next in the game, such as
 * whether the snake should grow after consuming food, or if the game should end.
 * 
 * @param snake Reference to the snake entity to update
 * @param food Reference to the food entity to update
 * @param map Reference to the game map for boundary checks
 * @return True if the game should continue, false if the game is over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collision
    if (check_collision(snake, map)) {
        return false; // Game over due to collision
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food (this may not be necessary here depending on how
        // the caller handles food generation, but we'll keep it for clarity)
        // food.generate(map, snake);
    }
    
    // Game continues
    return true;
}