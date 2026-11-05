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
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : game_over_(false) {}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * This method determines whether the snake's head position is outside the
 * valid map boundaries or intersects with its own body.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map against which to check collisions.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    const auto& head_position = snake.GetPosition();
    
    // Check if head is outside map boundaries
    if (!map.IsWithinBounds(head_position[0], head_position[1])) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding head itself)
    const auto& body = snake.GetBody();  // Note: This requires a getter method
    for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
        if (body[i][0] == head_position[0] && body[i][1] == head_position[1]) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * This method determines whether the snake's head position matches the
 * food's position, indicating successful consumption.
 * 
 * @param snake The snake entity to check for food consumption.
 * @param food The food item to check against.
 * @return True if the food was consumed, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    const auto& snake_position = snake.GetPosition();
    const auto& food_position = food.GetPosition();
    
    return (snake_position[0] == food_position.first && 
            snake_position[1] == food_position.second);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies all necessary state transitions such as growing
 * the snake when food is consumed or ending the game when collisions occur.
 * 
 * @param snake The snake entity whose state needs updating.
 * @param food The food item whose state might change.
 * @param map The game map (used for boundary checks).
 * @param game_over Reference to a boolean that will be set to true if the game should end.
 * @return True if the game state was updated successfully, false if the game should end.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        game_over = true;
        return false;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        snake.Grow();
        food.Generate(map);
    }
    
    return true;
}