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
 * @param snake The snake entity to check for collisions
 * @param map The game map to check against boundaries
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is within map boundaries
    if (!map.is_within_bounds(snake.get_head_position())) {
        return true;
    }
    
    // Check if snake head collides with any body segment
    auto head_position = snake.get_head_position();
    auto body_positions = snake.get_body_positions();
    
    // Skip the head position (index 0) when checking for collisions with body
    for (size_t i = 1; i < body_positions.size(); ++i) {
        if (body_positions[i] == head_position) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return true if the snake's head position matches the food position, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    return snake.get_head_position() == food.get_position();
}

/**
 * @brief Updates the game state based on the current conditions.
 * 
 * This method handles game state transitions such as growing the snake
 * when food is consumed and generating new food.
 * 
 * @param snake The snake entity to update
 * @param food The food item to update
 * @param map The game map used for food generation
 */
void Rules::update_game_state(Snake& snake, Food& food, const Map& map) const {
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map);
    }
}