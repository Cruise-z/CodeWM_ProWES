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
 * @param map Reference to the game map
 * @param snake Reference to the snake entity
 * @param food Reference to the food entity
 */
Rules::Rules(const Map& map, const Snake& snake, const Food& food)
    : map_(map),
      snake_(snake),
      food_(food) {}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * @return True if collision detected, false otherwise
 */
bool Rules::checkCollision() const {
    // Get snake head position
    Position head = snake_.getPosition();
    
    // Check boundary collision
    if (!map_.isValidPosition(head)) {
        return true;
    }
    
    // Check self collision
    if (snake_.checkSelfCollision()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @return True if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption() const {
    // If no food exists, return false
    if (!food_.exists()) {
        return false;
    }
    
    // Get snake head position and food position
    Position head = snake_.getPosition();
    Position food_pos = food_.getPosition();
    
    // Check if they match
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for growing the snake when food is consumed
 * and checking for game over conditions.
 */
void Rules::updateGameState() {
    // Check if food was consumed
    if (checkFoodConsumption()) {
        // Grow the snake
        snake_.grow();
        
        // Consume the food
        food_.consume();
    }
}