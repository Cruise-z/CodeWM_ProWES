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
 * This method determines if the snake's head position is invalid, which could
 * be due to collision with its own body or hitting the map edges.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.get_head_position();
    
    // Check if head position is outside the map boundaries
    if (!map.is_valid_position(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    // Get all body positions except the head
    auto body_positions = snake.get_body_positions();
    body_positions.erase(body_positions.begin());  // Remove head position
    
    // Check if head position matches any body segment
    return std::find(body_positions.begin(), body_positions.end(), head_position) != body_positions.end();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position,
 * indicating food consumption.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Check if food is active and snake head position matches food position
    if (!food.is_active()) {
        return false;
    }
    
    auto head_position = snake.get_head_position();
    auto food_position = food.get_position();
    
    return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake when
 * food is consumed, and potentially ending the game if a collision occurs.
 * 
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param map The game map (may be needed for boundary checks)
 * @return true if the game should continue, false if it should end
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions first
    if (check_collision(snake, map)) {
        return false;  // Game ends on collision
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(map);
    }
    
    return true;  // Game continues
}