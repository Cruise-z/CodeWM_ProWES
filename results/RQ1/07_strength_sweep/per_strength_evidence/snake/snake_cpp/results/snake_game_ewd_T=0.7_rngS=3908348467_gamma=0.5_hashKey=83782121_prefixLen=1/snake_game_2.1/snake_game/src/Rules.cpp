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
 * Initializes the rules engine with default settings.
 */
Rules::Rules() : is_game_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position intersects with any part
 * of its body or lies outside the map boundaries.
 * 
 * @param snake Reference to the snake entity
 * @param map Reference to the game map
 * @return true if a collision occurred
 * @return false if no collision occurred
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.get_position();
    
    // Check if head is outside map boundaries
    if (!map.is_within_bounds(head_position)) {
        return true;
    }
    
    // Check if head collides with any body segment
    auto body = snake.get_body();  // Assuming get_body() exists in Snake class
    
    // Skip the head (index 0) when checking for collisions with body
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head_position) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake Reference to the snake entity
 * @param food Reference to the food entity
 * @return true if food was consumed
 * @return false if no food was consumed
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_available()) {
        return false;
    }
    
    auto snake_head = snake.get_position();
    auto food_position = food.get_position();
    
    return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for advancing the game state,
 * such as growing the snake when food is consumed or ending
 * the game when a collision occurs.
 * 
 * @param snake Reference to the snake entity to potentially grow
 * @param food Reference to the food entity to potentially consume
 * @param map Reference to the game map for boundary checking
 * @return true if the game should continue
 * @return false if the game has ended
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        is_game_running_ = false;
        return false;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
    }
    
    return is_game_running_;
}