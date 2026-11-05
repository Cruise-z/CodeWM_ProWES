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
 * Initializes the rules manager with default settings.
 */
Rules::Rules()
    : is_game_running_(true) {}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * @param snake Reference to the snake to check for collisions
 * @param map Reference to the game map to check boundary collisions
 * @return True if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of map boundaries
    Position head = snake.GetPosition();
    if (!map.IsValidPosition(head)) {
        return true;
    }
    
    // Check if snake has collided with itself
    if (snake.HasCollidedWithSelf()) {
        return true;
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
    if (!food.IsAvailable()) {
        return false;
    }
    
    Position snake_head = snake.GetPosition();
    Position food_position = food.GetPosition();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake after
 * consuming food and checking for game over conditions.
 * 
 * @param snake Reference to the snake whose state needs updating
 * @param food Reference to the food whose state needs updating
 * @param map Reference to the game map
 * @return True if the game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        is_game_running_ = false;
        return false;
    }
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume();
        
        // Generate new food
        food.Generate(snake, map);
    }
    
    // Move the snake
    // Note: In a real implementation, this would be called with a direction
    // For now, we're assuming the snake moves automatically or through input
    // This is a placeholder for the actual movement logic
    
    return is_game_running_;
}