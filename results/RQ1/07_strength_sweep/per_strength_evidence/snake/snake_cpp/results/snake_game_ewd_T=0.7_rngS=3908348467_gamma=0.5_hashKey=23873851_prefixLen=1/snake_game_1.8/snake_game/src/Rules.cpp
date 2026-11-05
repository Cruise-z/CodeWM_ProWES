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
 * @brief Construct a new Rules object
 */
Rules::Rules() : game_over_(false) {}

/**
 * @brief Check if the snake has collided with itself or boundaries
 * 
 * Determines if the snake's head position collides with any part of its body
 * or goes outside the map boundaries.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check boundaries against
 * @return true if collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head = snake.get_head_position();
    
    // Check if head is outside map boundaries
    if (!map.is_within_bounds(head)) {
        return true;
    }
    
    // Check if head collides with any body segment
    const auto& body = snake.get_position();
    // Start from index 1 to skip the head itself
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed food
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake to check for food consumption
 * @param food The food to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Check if food is active and snake head is at food position
    if (!food.is_active()) {
        return false;
    }
    
    auto head = snake.get_head_position();
    auto food_pos = food.get_position();
    
    return head == food_pos;
}

/**
 * @brief Update the game state based on current conditions
 * 
 * This method applies game rules to update the state after each move.
 * It handles snake growth when food is consumed and detects game over conditions.
 * 
 * @param snake The snake whose state needs updating
 * @param food The food whose state needs updating
 * @param map The game map used for boundary checking
 * @return true if game should continue, false if game over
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
        
        // Generate new food
        food.generate(map);
    }
    
    // Game continues
    return true;
}