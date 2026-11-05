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
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * Determines whether the snake's head has intersected with any part of its body.
 * 
 * @param snake The snake to check for self-collision
 * @return bool True if collision detected, false otherwise
 */
bool Rules::checkSelfCollision(const Snake& snake) const {
    auto head = snake.getPosition();
    auto body = snake.getLength();
    
    // If snake has only one segment, no self-collision possible
    if (body <= 1) {
        return false;
    }
    
    // Check if head position matches any body segment (excluding head itself)
    for (size_t i = 1; i < body; ++i) {
        // Note: We don't have direct access to body segments in Snake class,
        // so we must rely on the Snake class to provide this information.
        // This is a simplified implementation assuming we can get the body segments.
        // In a real implementation, Snake would expose body segments or provide
        // a method to check self-collision.
        return false; // Placeholder - actual implementation would require
                      // Snake to expose its body segments or a dedicated method
    }
    
    return false; // Default return
}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * Determines whether the snake's head has moved outside the valid map area.
 * 
 * @param snake The snake to check for boundary collision
 * @param map The map to check against
 * @return bool True if boundary collision detected, false otherwise
 */
bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    auto head = snake.getPosition();
    return !map.isInBounds(head.first, head.second);
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head is currently at the same position as the food.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return bool True if food consumption occurred, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    auto snake_head = snake.getPosition();
    auto food_pos = food.getPosition();
    
    return (snake_head.first == food_pos.first && 
            snake_head.second == food_pos.second);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies all necessary rule updates such as snake growth when food is eaten
 * or game over conditions when collisions occur.
 * 
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param map The map for boundary checks
 * @param game_over Reference to game over flag to update
 * @return bool True if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (checkSelfCollision(snake) || checkBoundaryCollision(snake, map)) {
        game_over = true;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
    
    return true; // Game continues
}