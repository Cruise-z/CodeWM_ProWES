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
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * @param snake Reference to the snake to check
 * @param map Reference to the game map for boundary checks
 * @return True if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    Position head = snake.GetPosition();
    if (!map.IsValidPosition(head)) {
        return true;
    }
    
    // Check self collision
    return snake.HasCollidedWithSelf();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake Reference to the snake
 * @param food Reference to the food
 * @return True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.IsAvailable()) {
        return false;
    }
    
    Position snake_head = snake.GetPosition();
    Position food_position = food.GetPosition();
    
    // Simple distance-based check (assuming grid-based movement)
    // If snake head is at the same position as food, consider it consumed
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake
 * after food consumption and updating game over conditions.
 * 
 * @param snake Reference to the snake to update
 * @param food Reference to the food to update
 * @param map Reference to the game map
 * @return True if game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    // Check if food is consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Mark food as consumed
        food.Consume();
        
        // Generate new food
        food.Generate(snake, map);
    }
    
    // Game continues
    return true;
}