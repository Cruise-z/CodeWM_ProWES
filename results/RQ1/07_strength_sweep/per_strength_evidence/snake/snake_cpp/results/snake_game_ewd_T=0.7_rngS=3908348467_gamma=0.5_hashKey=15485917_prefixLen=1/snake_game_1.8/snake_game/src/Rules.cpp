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
 * @param map The game map that defines the boundaries and constraints
 */
Rules::Rules(const Map& map)
    : map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid due to
 * collision with its own body or the map boundaries.
 * 
 * @param snake The snake whose position is to be checked
 * @return true if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake) const {
    // Get the snake's head position
    const auto& head_position = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map_.isInBounds(head_position)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    const auto& body = snake.getBody();  // This method should be added to Snake class
    
    // Since we don't have access to body_ directly, we'll check if head position
    // matches any body segment except the first one (which is head)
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
 * This method determines if the snake's head position matches the food's
 * position, indicating that food has been consumed.
 * 
 * @param snake The snake whose position is to be checked
 * @param food The food item to check against
 * @return true if food has been consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    const auto& head_position = snake.getPosition();
    const auto& food_position = food.getPosition();
    
    return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the rules to update the game state, such as
 * making the snake grow when food is consumed.
 * 
 * @param snake The snake whose state needs to be updated
 * @param food The food item whose state may change
 */
void Rules::updateGameState(Snake& snake, Food& food) const {
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
    }
}