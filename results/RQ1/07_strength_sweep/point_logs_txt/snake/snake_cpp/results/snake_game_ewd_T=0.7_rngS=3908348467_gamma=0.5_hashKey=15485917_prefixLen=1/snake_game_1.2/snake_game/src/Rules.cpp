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
 * @param snake The snake entity to check for collisions
 * @param map The game map to check against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position (first element)
    const auto& head = snake.GetPosition().front();
    
    // Check if head is out of bounds
    if (!map.IsInBounds(head.first, head.second)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    // We start from index 1 to skip the head segment
    for (size_t i = 1; i < snake.GetPosition().size(); ++i) {
        if (snake.GetPosition()[i] == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake entity
 * @param food The food item
 * @return true if the snake's head position matches the food position, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // If food is not generated, no consumption can occur
    if (!food.IsGenerated()) {
        return false;
    }
    
    // Get the snake's head position (first element)
    const auto& head = snake.GetPosition().front();
    
    // Check if head position matches food position
    return head == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method determines whether the game should continue or end
 * based on collision detection and food consumption.
 * 
 * @param snake The snake entity
 * @param food The food item
 * @param map The game map
 * @return true if the game should continue, false if it should end
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
    // First check for collisions
    if (CheckCollision(snake, map)) {
        return false; // Game ends on collision
    }
    
    // Then check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        // Consume the food
        food.Consume();
        
        // Grow the snake
        snake.Grow();
        
        // Generate new food at a random position
        // For simplicity in this implementation, we'll place it at a fixed position
        // In a real game, this would be more sophisticated
        food.Generate(15, 15);
    }
    
    // If no collision and no food consumption, game continues
    return true;
}