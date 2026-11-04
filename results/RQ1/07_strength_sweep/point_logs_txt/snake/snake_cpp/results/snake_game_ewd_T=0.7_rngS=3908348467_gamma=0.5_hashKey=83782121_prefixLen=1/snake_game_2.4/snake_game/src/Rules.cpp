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
Rules::Rules() : is_game_running_(kDefaultGameRunning) {}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake's head has collided with the map boundaries
 * or with any of its own body segments.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map to check boundaries against.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    auto head_pos = snake.get_head_position();
    if (!map.is_within_bounds(head_pos)) {
        return true;
    }
    
    // Check if snake head collides with its own body
    auto body_positions = snake.get_body_positions();
    // Skip the head position (index 0) when checking for collisions with body
    for (size_t i = 1; i < body_positions.size(); ++i) {
        if (body_positions[i] == head_pos) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check.
 * @param food The food entity to check against.
 * @return bool True if the snake has consumed the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    auto snake_head = snake.get_head_position();
    auto food_pos = food.get_position();
    
    return snake_head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the consequences of food consumption (snake growth) and
 * collision detection (game over). This method should be called
 * after each game tick to advance the game state.
 * 
 * @param snake The snake entity whose state may change.
 * @param food The food entity whose state may change.
 * @param map The game map (used for boundary checks).
 * @return bool True if the game should continue, false if game over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        is_game_running_ = false;
        return false;
    }
    
    // Check if snake ate food
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate();
    }
    
    return is_game_running_;
}