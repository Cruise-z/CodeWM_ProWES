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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default parameters.
 */
Rules::Rules() : is_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get snake's head position
    Point head_position = snake.getPosition();
    
    // Check if head position is within map boundaries
    if (!map.isInBounds({head_position.x, head_position.y})) {
        return true;  // Collision with boundary
    }
    
    // In a more complete implementation, we would check for self-collision
    // For this simplified version, we assume no self-collision
    // (This would require tracking the snake's body segments)
    
    return false;  // No collision detected
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return bool True if the snake's head position matches the food position, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Point snake_head = snake.getPosition();
    Point food_position = food.getPosition();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles game state transitions such as growing the snake
 * when food is consumed, and potentially ending the game if a collision occurs.
 * 
 * @param snake The snake whose state needs to be updated
 * @param food The food whose state needs to be updated
 * @param map The game map
 * @param food_consumed Flag indicating whether food was consumed in the current frame
 * @param collision_occurred Flag indicating whether a collision occurred in the current frame
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map, 
                           bool food_consumed, bool collision_occurred) const {
    // Handle food consumption
    if (food_consumed) {
        // Grow the snake
        snake.grow();
        
        // Generate new food at a random position
        // In a more complete implementation, we'd avoid placing food on the snake
        food.generate({static_cast<int>(rand() % map.getWidth()), 
                      static_cast<int>(rand() % map.getHeight())});
    }
    
    // Handle collisions
    if (collision_occurred) {
        is_running_ = false;  // Stop the game
    }
}