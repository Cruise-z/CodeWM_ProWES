/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Rules.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rule engine with default settings.
 */
Rules::Rules()
    : score_(0) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid due to
 * collision with its own body or the game map boundaries.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check boundaries against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_pos = snake.get_head_position();
    
    // Check if head is outside map boundaries
    if (!map.is_within_bounds(head_pos.first, head_pos.second)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    auto body = snake.get_body();  // Assuming Snake has a get_body() method
    for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
        if (body[i] == head_pos) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head is currently occupying the same
 * position as the food.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return bool True if food has been consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Get snake head position and food position
    auto snake_head = snake.get_head_position();
    auto food_pos = food.get_position();
    
    // Check if they occupy the same position
    return (snake_head == food_pos);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the necessary state changes such as growing the
 * snake when food is consumed or ending the game if a collision occurs.
 * 
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param map The game map (passed for boundary checking)
 * @return bool True if the game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions first
    if (check_collision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Increment score
        score_ += kDefaultScoreIncrement;
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate();
    }
    
    // Game continues
    return true;
}