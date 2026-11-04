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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <vector>

/**
 * @brief Check if the snake has collided with boundaries or itself.
 * 
 * Determines whether the snake's current position violates game boundaries
 * or causes a self-collision.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return true If a collision is detected.
 * @return false If no collision is detected.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is outside map boundaries
    if (!map.IsInside(snake.GetPosition())) {
        return true;
    }
    
    // Check for self-collision
    return CheckSelfCollision(snake);
}

/**
 * @brief Check if the snake has consumed food.
 * 
 * Determines whether the snake's head is currently positioned at the same
 * location as the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return true If the snake has consumed the food.
 * @return false If the snake has not consumed the food.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    const auto& snake_head = snake.GetPosition();
    const auto& food_position = food.GetPosition();
    
    // Check if snake head position matches food position
    return (snake_head[0] == food_position[0] && snake_head[1] == food_position[1]);
}

/**
 * @brief Update the game state based on current conditions.
 * 
 * This method applies game rules to update the state, such as growing
 * the snake when food is consumed or ending the game if a collision occurs.
 * 
 * @param snake The snake whose state needs updating.
 * @param food The food whose state needs updating.
 * @param map The game map.
 * @param game_over Reference to a boolean indicating game over state.
 * @return true If the game state was updated successfully.
 * @return false If an error occurred during state update.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Generate new food at a random position (simplified implementation)
        // In a real game, this would be more sophisticated
        food.Generate({5, 5});  // Placeholder position
    }
    
    return true;
}

/**
 * @brief Helper method to check for self-collision.
 * 
 * Checks if the snake's head collides with any of its body segments.
 * 
 * @param snake The snake to check for self-collision.
 * @return true If a self-collision is detected.
 * @return false If no self-collision is detected.
 */
bool Rules::CheckSelfCollision(const Snake& snake) const {
    const auto& head = snake.GetPosition();
    
    // Skip the head (index 0) as it's always at the head position
    for (size_t i = 1; i < snake.GetPosition().size(); ++i) {
        const auto& segment = snake.GetPosition();
        if (segment[0] == head[0] && segment[1] == head[1]) {
            return true;
        }
    }
    
    return false;
}