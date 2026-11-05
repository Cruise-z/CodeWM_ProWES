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
#include <utility>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() : is_running_(true) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake Reference to the snake object to check.
 * @param map Reference to the map object to check against.
 * @return bool True if collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.GetPosition();
    
    // Check if head is outside map boundaries
    if (!map.IsValidPosition(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    // We need to check if the head position matches any body segment
    auto body = snake.GetBody();  // This method needs to be added to Snake class
    
    // Skip the head (index 0) as it's always equal to itself
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head_position) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake Reference to the snake object to check.
 * @param food Reference to the food object to check against.
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.IsPresent()) {
        return false;
    }
    
    auto snake_head = snake.GetPosition();
    auto food_position = food.GetPosition();
    
    return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method should be called after each game tick to update
 * the overall game state according to the defined rules.
 * 
 * @param snake Reference to the snake object to update.
 * @param food Reference to the food object to update.
 * @param map Reference to the map object to update.
 * @return bool True if game should continue, false if game over.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        is_running_ = false;
        return false;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume();
        
        // Generate new food
        food.Generate();
    }
    
    return is_running_;
}