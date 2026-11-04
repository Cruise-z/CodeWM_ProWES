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
 * Initializes the rules with references to the game components
 * needed to enforce game rules.
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake has collided with the map boundaries or with its own body.
 * 
 * @param snake Reference to the snake object to check.
 * @param map Reference to the map object to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_pos = snake.get_head_position();
    
    // Check boundary collision
    if (!map.is_within_bounds(head_pos.first, head_pos.second)) {
        return true;
    }
    
    // Check self collision (skip the head when checking body segments)
    auto body_positions = snake.get_body_positions();
    if (body_positions.size() < 2) {
        return false;  // No body to collide with
    }
    
    // Skip the head (first element) when checking for self collision
    auto body_segments = body_positions;
    body_segments.erase(body_segments.begin());  // Remove head
    
    // Check if head position matches any body segment
    return std::find(body_segments.begin(), body_segments.end(), head_pos) != body_segments.end();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head is currently at the same position as the food.
 * 
 * @param snake Reference to the snake object to check.
 * @param food Reference to the food object to check against.
 * @return true if food has been consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Only check if food is active
    if (!food.is_active()) {
        return false;
    }
    
    // Get snake head position and food position
    auto head_pos = snake.get_head_position();
    auto food_pos = food.get_position();
    
    // Check if they are at the same position
    return head_pos == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the appropriate game logic based on whether food was consumed
 * and if any collisions occurred. This method should be called after
 * moving the snake and before rendering the next frame.
 * 
 * @param snake Reference to the snake object to update.
 * @param food Reference to the food object to update.
 * @param map Reference to the map object to validate against.
 * @return true if the game should continue, false if game over.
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
        food.generate();
    }
    
    // Game continues if not over
    return !game_over_;
}