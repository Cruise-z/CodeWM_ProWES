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
Rules::Rules() : is_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Evaluates whether the snake's head position is invalid due to
 * self-collision or going out of bounds.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    const auto& head = snake.get_position();
    
    // Check if head is out of bounds
    if (!map.is_within_bounds(head[0], head[1])) {
        return true;
    }
    
    // Check for self-collision
    // Iterate through snake body segments (excluding head)
    for (std::size_t i = 1; i < snake.get_length(); ++i) {
        const auto& segment = snake.get_position();
        if (segment[0] == head[0] && segment[1] == head[1]) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Return false if food is already consumed
    if (food.is_consumed()) {
        return false;
    }
    
    // Get positions
    const auto& snake_head = snake.get_position();
    const auto& food_pos = food.get_position();
    
    // Check if positions match
    return (snake_head[0] == food_pos[0] && snake_head[1] == food_pos[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state of the snake and food
 * based on whether food was consumed and if collisions occurred.
 * 
 * @param snake The snake whose state needs updating
 * @param food The food whose state needs updating
 * @param map The game map for boundary checking
 * @return true if the game should continue, false if it should end
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions first
    if (check_collision(snake, map)) {
        return false;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map.get_width(), map.get_height());
    }
    
    return true;
}