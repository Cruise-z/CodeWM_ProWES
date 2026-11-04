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
Rules::Rules() : is_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is outside the map boundaries
 * or intersects with any of its own body segments.
 * 
 * @param snake The snake object to check for collisions.
 * @param map The game map to check against.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_pos = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head_pos.first, head_pos.second)) {
        return true;
    }
    
    // Check if head collides with body
    // We skip the first element since that's the head itself
    auto body = snake.getBody();  // This method needs to be added to Snake class
    
    // Since we don't have access to body_ directly, we'll check
    // if head position matches any body segment (excluding head)
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head_pos) {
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
 * @param snake The snake object to check.
 * @param food The food object to check against.
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.isConsumed()) {
        return false;
    }
    
    auto snake_head = snake.getPosition();
    auto food_pos = food.getPosition();
    
    return (snake_head == food_pos);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the appropriate game rules to update the state, such as
 * making the snake grow when food is consumed.
 * 
 * @param snake The snake object to update.
 * @param food The food object to update.
 * @param map The game map (used for boundary checks).
 * @return bool True if the game should continue, false if game over.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collision first
    if (checkCollision(snake, map)) {
        is_running_ = false;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
    
    return is_running_;
}