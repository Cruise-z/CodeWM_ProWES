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
 * @param snake The snake to check for collisions
 * @param map The game map to check boundaries against
 * @return true if collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (!map.isInBounds(snake.getHead())) {
        return true;
    }
    
    // Check if snake head collides with any part of its body
    const auto& body = snake.getBody();
    if (body.size() < 2) {
        return false;  // No collision possible with less than 2 body segments
    }
    
    // Start from index 1 to skip head comparison with itself
    for (std::size_t i = 1; i < body.size(); ++i) {
        if (snake.getHead() == body[i]) {
            return true;  // Collision with body
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return true if snake head occupies food position, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;  // Can't consume inactive food
    }
    
    return snake.getHead() == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method orchestrates the application of game rules and determines
 * if the game should continue or end.
 * 
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param map The game map for boundary checks
 * @return true if game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions first
    if (check_collision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    // Check if snake has consumed food
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(snake, map);
    }
    
    // Check if snake has reached maximum length (optional rule)
    if (snake.getBody().size() > kMaxSnakeLength) {
        return false;  // Game over due to maximum snake length
    }
    
    return true;  // Continue game
}