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
 * does not maintain state about the game, but rather makes decisions
 * based on the current state of the game components passed to its methods.
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is invalid due to collision
 * with its own body or with the edges of the game map.
 * 
 * @param snake The current snake state
 * @param map The game map boundaries
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is outside map boundaries
    if (!map.is_within_bounds(snake.get_head_position())) {
        return true;
    }
    
    // Check if snake head collides with its own body
    const auto& body_positions = snake.get_body_positions();
    const auto& head_position = snake.get_head_position();
    
    // Start from index 1 to skip the head position (which is always equal to itself)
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
 * Determines if the snake's head position matches the food's position,
 * indicating that food has been consumed.
 * 
 * @param snake The current snake state
 * @param food The current food state
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    return snake.get_head_position() == food.get_position();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to determine the next state of the game. This includes
 * checking for collisions, food consumption, and potentially ending the game.
 * 
 * @param snake Reference to the snake that may need to grow
 * @param food Reference to the food that may need to be consumed
 * @param map The game map for boundary checking
 * @return bool True if the game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate();
    }
    
    // Game continues if no collision occurred
    return !game_over_;
}