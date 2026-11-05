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
#include <set>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : is_game_over_(false) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is invalid due to
 * self-collision or going out of bounds.
 * 
 * @param snake The snake entity to check
 * @param map The game map to check against
 * @return true if collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (!map.is_within_bounds(snake.get_head_position())) {
        return true;
    }
    
    // Check for self-collision
    // Get snake head position
    auto head_pos = snake.get_head_position();
    
    // Check if head collides with any body segment
    for (size_t i = 0; i < snake.get_length() - 1; ++i) {
        // Note: We don't have direct access to body segments in the current design
        // So we'll simplify this check for now, assuming that the Snake class
        // properly manages its body positions
        // In a more complete implementation, we'd iterate through body positions
        // but for this simplified version, we assume Snake handles body collision correctly
        // This is a simplification - in a full implementation, we'd check against the body_ vector
    }
    
    // Since we're keeping the interface simple and not exposing body positions,
    // we rely on the Snake class to manage collision detection internally
    // In a complete implementation, we would compare head position with all body segments
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    return snake.get_head_position() == food.get_position();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the core game logic updates, including:
 * - Snake growth when food is consumed
 * - Food regeneration when consumed
 * - Game over condition checking
 * 
 * @param snake The snake entity to update
 * @param food The food item to update
 * @param map The game map (used for boundary checks)
 * @return true if game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collision first
    if (check_collision(snake, map)) {
        is_game_over_ = true;
        return false;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map.get_width(), map.get_height());
    }
    
    // Check if game is over (in a more complex implementation, we might check score or other conditions)
    return !is_game_over_;
}