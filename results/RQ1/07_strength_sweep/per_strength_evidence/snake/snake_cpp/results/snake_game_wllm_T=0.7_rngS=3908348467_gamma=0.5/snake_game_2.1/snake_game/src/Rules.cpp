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
 * Initializes the rules engine with default parameters.
 */
Rules::Rules()
    : is_game_over_(false) {
}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines whether the snake has collided with the map boundaries
 * or with any part of its own body.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map defining the boundaries.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is outside map boundaries
    auto head_position = snake.GetPosition().front();
    if (!map.IsValidPosition(head_position.first, head_position.second)) {
        return true;
    }
    
    // Check if snake has collided with itself
    return snake.HasCollision();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check.
 * @param food The food item to check against.
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.IsConsumed()) {
        return false;
    }
    
    auto snake_head = snake.GetPosition().front();
    auto food_position = food.GetPosition();
    
    return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the game rules to update the state of the game
 * after each iteration. It handles snake growth when food is consumed
 * and sets the game over flag if a collision occurs.
 * 
 * @param snake Reference to the snake entity to update.
 * @param food Reference to the food item to update.
 * @param map The game map for boundary checking.
 * @param is_game_over Reference to the game over flag to update.
 * @return bool True if the game state was updated successfully, false otherwise.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& is_game_over) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        is_game_over = true;
        return true;
    }
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        snake.Grow();
        food.Consume();
    }
    
    return true;
}