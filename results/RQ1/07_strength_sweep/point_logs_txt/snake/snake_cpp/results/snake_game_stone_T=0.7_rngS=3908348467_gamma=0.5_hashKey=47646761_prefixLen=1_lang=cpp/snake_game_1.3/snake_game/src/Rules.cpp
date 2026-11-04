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
 * @param map Reference to the game map.
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 */
Rules::Rules(const Map& map, const Snake& snake, const Food& food)
    : map_(map),
      snake_(snake),
      food_(food) {}

/**
 * @brief Checks for collisions between snake and walls or itself.
 * 
 * @return True if collision occurs, false otherwise.
 */
bool Rules::checkCollision() const {
    // Get the snake's head position
    Position head = snake_.getPosition();
    
    // Check if head is out of bounds
    if (!map_.isInBounds(head)) {
        return true;
    }
    
    // Check if head collides with any part of the snake's body
    // (excluding the head itself)
    std::vector<Position> body = snake_.getBody();
    body.erase(body.begin());  // Remove head from body for collision check
    
    return std::find(body.begin(), body.end(), head) != body.end();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @return True if food is consumed, false otherwise.
 */
bool Rules::checkFoodConsumption() const {
    // Check if food exists and snake head is at the same position as food
    if (!food_.exists()) {
        return false;
    }
    
    Position head = snake_.getPosition();
    Position food_pos = food_.getPosition();
    
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for growing the snake when food is eaten
 * and checking for game over conditions.
 */
void Rules::updateGameState() {
    // Check if food was consumed
    if (checkFoodConsumption()) {
        // Grow the snake
        snake_.grow();
        
        // Consume the food
        food_.consume();
        
        // Generate new food
        food_.generate();
    }
}