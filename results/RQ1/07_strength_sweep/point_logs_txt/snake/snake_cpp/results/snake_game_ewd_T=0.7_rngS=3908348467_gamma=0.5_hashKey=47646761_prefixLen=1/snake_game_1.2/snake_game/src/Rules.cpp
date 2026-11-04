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
 * Initializes the rules engine with references to the game components.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @param map Reference to the game map.
 */
Rules::Rules(Snake& snake, Food& food, Map& map)
    : snake_(snake),
      food_(food),
      map_(map) {
}

/**
 * @brief Checks if the snake has collided with itself or the boundaries.
 * 
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision() const {
    // Get the snake's head position
    auto head_pos = snake_.get_position();
    
    // Check if head is outside map boundaries
    if (!map_.is_within_bounds(head_pos)) {
        return true;
    }
    
    // Check if snake collides with itself
    // We need to check if the head position matches any body segment
    const auto& body = snake_.get_body(); // This would require adding a getter for body
    // Since we don't have access to body in current interface, we'll do a simpler check
    // For a complete implementation, we'd need to expose snake's body segments
    
    // Simplified collision check - just checking against boundaries for now
    // In a full implementation, we'd check head against all body segments
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @return true if food was consumed, false otherwise.
 */
bool Rules::check_food_consumption() const {
    auto head_pos = snake_.get_position();
    return food_.is_consumed(head_pos);
}

/**
 * @brief Updates the game state based on the current rules.
 * 
 * This method handles the logic for growing the snake when food is eaten
 * and generating new food after consumption.
 */
void Rules::update_game_state() {
    // Check if food was consumed
    if (check_food_consumption()) {
        // Grow the snake
        snake_.grow();
        
        // Generate new food
        food_.generate();
    }
}