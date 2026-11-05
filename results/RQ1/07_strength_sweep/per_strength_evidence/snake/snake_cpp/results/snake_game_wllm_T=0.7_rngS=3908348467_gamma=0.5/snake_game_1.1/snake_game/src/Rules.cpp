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
 * @brief Checks if the snake has collided with the boundaries or itself.
 * 
 * @param snake Reference to the snake to check for collisions
 * @param map Reference to the game map to check boundary collisions
 * @return True if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    if (!map.IsValidPosition(snake.GetPosition())) {
        return true;
    }
    
    // Check self collision (excluding head)
    auto head_position = snake.GetPosition();
    auto body_positions = snake.GetBodyPositions();
    
    // Iterate through body positions starting from index 1 (skip head)
    for (size_t i = 1; i < body_positions.size(); ++i) {
        if (body_positions[i].x == head_position.x && 
            body_positions[i].y == head_position.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake Reference to the snake to check for food consumption
 * @param food Reference to the food to check against
 * @return True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.IsActive()) {
        return false;
    }
    
    auto snake_position = snake.GetPosition();
    auto food_position = food.GetPosition();
    
    return (snake_position.x == food_position.x && 
            snake_position.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake after
 * food consumption and checking for game over conditions.
 * 
 * @param snake Reference to the snake to update
 * @param food Reference to the food to update
 * @param map Reference to the game map (for future use)
 * @return True if game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        return false; // Game over due to collision
    }
    
    // Check if food is consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume();
        
        // Generate new food
        food.Generate(snake, map);
    }
    
    // Game continues
    return true;
}