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
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * @param snake Reference to the snake entity.
 * @param map Reference to the game map.
 * @return True if the snake's head is out of bounds, false otherwise.
 */
bool Rules::check_boundary_collision(const Snake& snake, const Map& map) const {
    const std::vector<int> head_position = snake.get_head_position();
    return map.is_out_of_bounds(head_position);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @param snake Reference to the snake entity.
 * @return True if the snake has collided with itself, false otherwise.
 */
bool Rules::check_self_collision(const Snake& snake) const {
    return snake.check_self_collision();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @return True if the snake's head position matches the food position, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (food.is_consumed()) {
        return false;
    }
    
    const std::vector<int> snake_head = snake.get_head_position();
    const std::vector<int> food_position = food.get_position();
    
    return (snake_head[0] == food_position[0] && snake_head[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for:
 * - Growing the snake when food is consumed
 * - Checking for game over conditions
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @param map Reference to the game map.
 * @return True if the game should continue, false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision
    if (check_boundary_collision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    // Check for self collision
    if (check_self_collision(snake)) {
        game_over_ = true;
        return false;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
    }
    
    // Game continues if not over
    return !game_over_;
}