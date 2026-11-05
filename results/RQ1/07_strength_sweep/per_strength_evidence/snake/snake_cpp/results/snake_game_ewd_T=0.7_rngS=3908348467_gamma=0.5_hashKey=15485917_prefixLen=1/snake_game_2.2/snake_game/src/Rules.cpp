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
 * @brief Checks if the snake has collided with walls or itself.
 * 
 * This method determines whether the snake's head position is outside
 * the map boundaries or intersects with any of its own body segments.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is outside map boundaries
    if (!map.IsWithinBounds(snake.GetHead())) {
        return true;
    }
    
    // Check if snake head collides with its own body
    return CheckSelfCollision(snake);
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * This method determines whether the snake's head is at the same position
 * as the food item, indicating food consumption.
 * 
 * @param snake The snake to check
 * @param food The food item to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.IsAvailable()) {
        return false;
    }
    
    return snake.GetHead() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as:
 * - Growing the snake when food is consumed
 * - Updating food position after consumption
 * - Detecting game over conditions
 * 
 * @param snake The snake whose state needs updating
 * @param food The food item whose state needs updating
 * @param map The game map (used for boundary checks)
 * @return true if the game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions first
    if (CheckCollision(snake, map)) {
        return false; // Game over
    }
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume();
        
        // Generate new food
        food.Generate(map);
    }
    
    return true; // Game continues
}

/**
 * @brief Helper method to check if snake head collides with body segments.
 * 
 * @param snake The snake to check
 * @return true if head collides with body, false otherwise
 */
bool Rules::CheckSelfCollision(const Snake& snake) const {
    Point head = snake.GetHead();
    
    // Skip the head segment when checking for collision with body
    auto segments = snake.GetSegments();
    segments.erase(segments.begin()); // Remove head segment
    
    return std::find(segments.begin(), segments.end(), head) != segments.end();
}