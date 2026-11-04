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
 * Initializes the rules engine with default settings. The rules engine
 * requires references to the snake, food, and map to perform its evaluations.
 */
Rules::Rules()
    : is_game_running_(true) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Evaluates whether the snake's head position intersects with any part of
 * its own body or goes outside the map boundaries. This determines if the
 * game should end.
 * 
 * @param snake The snake entity to check for collisions
 * @param map The game map that defines boundaries
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_pos = snake.get_head_position();
    
    // Check if head is outside map boundaries
    if (!map.is_within_bounds(head_pos.first, head_pos.second)) {
        return true;
    }
    
    // Check if head collides with any part of the snake's body
    // (excluding the head itself)
    auto body = snake.get_body();  // We need to add this method to Snake class
    
    // For now, let's assume we have access to body directly
    // In practice, this would require a getter method in Snake
    // Since we don't have direct access to body, we'll check if head
    // position matches any other body segment
    for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
        if (body[i] == head_pos) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food's position,
 * indicating that the snake has eaten the food.
 * 
 * @param snake The snake entity to check against food
 * @param food The food item to check against snake
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    auto snake_head = snake.get_head_position();
    auto food_pos = food.get_position();
    
    return (snake_head == food_pos);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to transition the game from one state to another.
 * This might include growing the snake when food is consumed, updating
 * scores, or preparing for the next game cycle.
 * 
 * @param snake The snake entity whose state needs updating
 * @param food The food item whose state needs updating
 * @param map The game map used for boundary checks
 * @return true if the game state was successfully updated, false otherwise
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate();
    }
    
    // Check for collisions
    if (check_collision(snake, map)) {
        is_game_running_ = false;
        return false;
    }
    
    return true;
}