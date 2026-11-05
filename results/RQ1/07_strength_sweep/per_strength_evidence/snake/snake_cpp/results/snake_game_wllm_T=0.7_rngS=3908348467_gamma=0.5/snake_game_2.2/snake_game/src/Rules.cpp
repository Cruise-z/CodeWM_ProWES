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
 * Initializes the rules with default settings.
 */
Rules::Rules() : is_game_over_(false) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method evaluates whether the snake's head position intersects
 * with any of its body segments or goes outside the map boundaries.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map defining valid boundaries.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto snake_positions = snake.GetPosition();
    if (snake_positions.empty()) {
        return false;
    }
    
    auto head = snake_positions.front();
    
    // Check if head position is outside map boundaries
    if (!map.IsValidPosition(head.first, head.second)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding head itself)
    // We start from index 1 to skip the head position
    for (size_t i = 1; i < snake_positions.size(); ++i) {
        if (snake_positions[i] == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * This method determines whether the snake's head position matches
 * the food's position, indicating consumption.
 * 
 * @param snake The snake entity to check.
 * @param food The food item to check against.
 * @return bool True if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Get the snake's head position
    auto snake_positions = snake.GetPosition();
    if (snake_positions.empty()) {
        return false;
    }
    
    auto head = snake_positions.front();
    
    // Get food position
    auto food_position = food.GetPosition();
    
    // Check if head position matches food position
    return (head == food_position);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the game rules to update the state of the game
 * components. It handles snake growth when food is consumed and manages
 * the food generation after consumption.
 * 
 * @param snake The snake entity to update.
 * @param food The food item to update.
 * @param map The game map for boundary checks.
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 * @return bool True if the game state was updated successfully, false if game over.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, 
                           int map_width, int map_height) {
    // Check if game is already over
    if (is_game_over_) {
        return false;
    }
    
    // Check for collisions
    if (CheckCollision(snake, map)) {
        is_game_over_ = true;
        return false;
    }
    
    // Check if food is consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume();
        
        // Generate new food
        food.Generate(map_width, map_height, snake.GetPosition());
    }
    
    return true;
}