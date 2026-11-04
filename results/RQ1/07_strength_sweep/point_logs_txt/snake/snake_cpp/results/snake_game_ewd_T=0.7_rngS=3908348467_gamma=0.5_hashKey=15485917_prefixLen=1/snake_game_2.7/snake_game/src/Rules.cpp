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
 * Initializes the rules engine with default parameters.
 */
Rules::Rules()
    : score_(0),
      game_over_(false) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (!map.is_within_bounds(snake.get_position())) {
        return true;
    }
    
    // Check if snake head collides with any body segment
    const auto& body = snake.get_body();
    Position head = snake.get_position();
    
    // Skip the first element (head) since we're comparing head with body
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_available()) {
        return false;
    }
    
    return snake.get_position() == food.get_position();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the transition of game state, such as
 * increasing score, growing the snake, or ending the game.
 * 
 * @param snake Reference to the snake object to update
 * @param food Reference to the food object to update
 * @param map Reference to the map object (for boundary checks)
 * @return true if game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Increase score
        score_ += 10;
    }
    
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    return true;
}