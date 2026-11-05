#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Checks if the snake has collided with the boundaries or itself.
 * 
 * Determines if the snake's head position is outside the map boundaries
 * or intersects with any of its body segments.
 * 
 * @param snake Reference to the snake entity to check.
 * @param map Reference to the game map for boundary checks.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    const auto head_position = snake.get_head_position();
    if (map.is_boundary_collision(head_position)) {
        return true;
    }
    
    // Check self collision
    if (snake.check_self_collision()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @return True if the snake has eaten the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    const auto snake_head = snake.get_head_position();
    const auto food_position = food.get_position();
    
    return (snake_head[0] == food_position[0] && snake_head[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the rules to determine what happens next in the game.
 * This includes checking for collisions, food consumption, and updating game state.
 * 
 * @param snake Reference to the snake entity to potentially grow.
 * @param food Reference to the food entity to possibly consume.
 * @param map Reference to the game map for boundary checks.
 * @return True if the game should continue, false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
    }
    
    return !game_over_;
}