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
 * Initializes the rules with default settings and references
 * to the game components.
 */
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is invalid due to
 * collision with its own body or the game map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.GetPosition();
    
    // Check if head is outside map boundaries
    if (!map.IsWithinBounds(head_position)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    auto body = snake.GetBody();  // This method needs to be added to Snake class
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
 * This method applies game rules to update the state, such as
 * growing the snake when food is consumed or ending the game
 * when a collision occurs.
 * 
 * @param snake The snake whose state needs updating.
 * @param food The food whose state needs updating.
 * @param map The game map for boundary checking.
 * @param game_over Reference to the game over flag to update.
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        game_over = true;
        return;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        snake.Grow();
        food.Consume();
        food.Generate();
    }
}