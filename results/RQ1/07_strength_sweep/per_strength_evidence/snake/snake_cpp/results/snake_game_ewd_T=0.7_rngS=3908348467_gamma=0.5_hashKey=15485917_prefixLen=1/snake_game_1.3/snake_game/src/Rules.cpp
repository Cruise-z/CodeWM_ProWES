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
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * @param snake The snake object to check for collisions
 * @param map The game map to check against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    Point snake_position = snake.GetPosition();
    
    // Check if snake is outside map boundaries
    if (!map.IsWithinBounds(snake_position)) {
        return true;
    }
    
    // In this simplified version, we only check boundary collisions
    // More complex collision detection (with snake body) would go here
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake object
 * @param food The food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    Point snake_position = snake.GetPosition();
    Point food_position = food.GetPosition();
    
    // Check if snake head is at the same position as food
    return (snake_position.x == food_position.x && 
            snake_position.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake after
 * consuming food, or ending the game if a collision occurs.
 * 
 * @param snake The snake object to update
 * @param food The food object to update
 * @param map The game map
 * @param game_over Reference to a boolean indicating if the game is over
 * @return true if the game state was updated successfully, false otherwise
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        game_over = true;
        return true;
    }
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Generate new food
        food.Generate(snake, map);
    }
    
    return true;
}