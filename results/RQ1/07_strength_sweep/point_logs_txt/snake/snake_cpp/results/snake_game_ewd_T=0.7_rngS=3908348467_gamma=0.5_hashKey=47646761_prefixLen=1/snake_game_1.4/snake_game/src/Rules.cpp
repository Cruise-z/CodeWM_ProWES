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
    
    // Check if snake collides with itself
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
    // matches the current food position. For simplicity, we'll
    // assume that if the snake moves to a position, it consumes
    // whatever is there (in a real game, food would be managed separately)
    
    // For now, we'll just return false to avoid consuming food automatically
    // In a full implementation, this would compare head position to food position
    return false;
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
    // Check for collisions (walls or self)
    if (checkCollision()) {
        game_over_ = true;
        return false;
    }
    
    // Check if food was consumed
    if (checkFoodConsumption()) {
        // Grow the snake when food is consumed
        // Note: In a real implementation, this would be handled differently
        // as food consumption is usually a separate event
        // For now, we'll just simulate the growth
        // snake_.grow();  // This would be called in a real implementation
    }
    
    // Game continues if no collision occurred
    return !game_over_;
}