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
      food_(food),
      game_over_(false) {}

/**
 * @brief Checks for collisions between snake and walls or self.
 * 
 * @return true if collision detected, false otherwise
 */
bool Rules::checkCollision() const {
    // Check if snake head is out of bounds
    Position head = snake_.getPosition();
    if (!map_.isInBounds(head)) {
        return true;
    }
    
    // Check if snake has collided with itself
    return snake_.checkSelfCollision();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @return true if food consumed, false otherwise
 */
bool Rules::checkFoodConsumption() const {
    // Get the snake's head position
    Position head = snake_.getPosition();
    
    // In a more complex implementation, we'd check if this position
    // matches the current food position
    // For now, we'll assume food is always consumable at the snake's head
    // This would normally involve checking against actual food positions
    return false;  // Placeholder - actual implementation depends on food tracking
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles game state transitions such as growing the snake
 * when food is consumed and checking for game over conditions.
 * 
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState() {
    // Check for collisions
    if (checkCollision()) {
        game_over_ = true;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption()) {
        // Grow the snake when food is consumed
        snake_.grow();
    }
    
    // In a more complex implementation, we would:
    // 1. Check if food needs to be regenerated
    // 2. Update score
    // 3. Handle level progression
    // For now, we just return true to continue the game
    
    return !game_over_;
}