#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
    // Initialize rules engine with default settings
}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * @param snake Reference to the snake entity.
 * @param map Reference to the game map.
 * @return True if the snake's head is outside the map boundaries; false otherwise.
 */
bool Rules::check_boundary_collision(const Snake& snake, const Map& map) const {
    auto head_position = snake.get_head_position();
    return !map.is_within_bounds(head_position);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @param snake Reference to the snake entity.
 * @return True if the snake's head has intersected with any of its body segments; false otherwise.
 */
bool Rules::check_self_collision(const Snake& snake) const {
    return snake.check_self_collision();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @return True if the snake's head position matches the food position; false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    auto snake_head = snake.get_head_position();
    auto food_position = food.get_position();
    
    return (snake_head[0] == food_position[0] && snake_head[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the transition between different game states,
 * such as updating score, checking win/lose conditions, etc.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @param map Reference to the game map.
 * @return True if the game should continue; false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision or self collision
    if (check_boundary_collision(snake, map) || check_self_collision(snake)) {
        return false;  // Game over
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate();
    }
    
    // Game continues
    return true;
}