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
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with itself or boundaries.
 * 
 * Determines whether the snake's head position violates game boundaries
 * or collides with its own body segments.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check boundaries against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.GetPosition();
    
    // Check if head is outside map boundaries
    if (!map.IsWithinBounds(head_position)) {
        return true;
    }
    
    // Check if head collides with any body segment
    auto body = snake.GetBody();  // Assuming Snake has GetBody() method
    // Skip the first element (head) when checking for collisions with body
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head_position) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food to check against.
 * @return true if food was consumed, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return snake.GetPosition() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state, such as growing the snake
 * when food is consumed or ending the game when collisions occur.
 * 
 * @param snake The snake whose state needs updating.
 * @param food The food whose state needs updating.
 * @param map The game map to check boundaries against.
 * @param game_over Reference to boolean flag indicating game over state.
 * @return true if game state was updated successfully, false otherwise.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        snake.Grow();
        food.Consume();
        food.Generate();
    }
    
    return true;
}