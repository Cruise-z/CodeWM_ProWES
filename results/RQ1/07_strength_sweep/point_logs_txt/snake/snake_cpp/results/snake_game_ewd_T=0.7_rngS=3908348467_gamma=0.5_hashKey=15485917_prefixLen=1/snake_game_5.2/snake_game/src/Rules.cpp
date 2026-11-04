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
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake object to check for collisions
 * @param map The game map to check boundaries against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is within map boundaries
    if (!map.is_within_boundaries(snake.get_head_position())) {
        return true;
    }
    
    // Check if snake head collides with any body segment
    auto head_position = snake.get_head_position();
    auto body_positions = snake.get_body_positions();
    
    // Skip the first element (head) since we're comparing head with body
    for (size_t i = 1; i < body_positions.size(); ++i) {
        if (body_positions[i] == head_position) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake object to check
 * @param food The food object to check against
 * @return true if the snake's head position matches the food position, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    return food.consume(snake.get_head_position());
}

/**
 * @brief Updates the game state based on the current conditions.
 * 
 * This method determines whether the game should continue or end based on
 * collision detection and food consumption checks.
 * 
 * @param snake The snake object
 * @param food The food object
 * @param map The game map
 * @param game_over Reference to a boolean indicating if the game is over
 * @param score Reference to an integer representing the current score
 * @return true if the game should continue, false if it should end
 */
bool Rules::update_game_state(const Snake& snake, 
                              const Food& food, 
                              const Map& map, 
                              bool& game_over, 
                              int& score) const {
    // Check for collisions first
    if (check_collision(snake, map)) {
        game_over = true;
        return false;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        score += 10;
        return true;
    }
    
    // If no collisions or food consumption, game continues
    return true;
}