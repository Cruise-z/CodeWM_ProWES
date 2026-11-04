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
 * @param map The game map used for boundary and collision checks
 */
Rules::Rules(const Map& map)
    : map_(map) {
}

/**
 * @brief Checks if the snake has collided with boundaries or itself.
 *
 * @param snake The snake to check for collisions
 * @param map The game map used for boundary checks
 * @return True if collision detected, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.GetHeadPosition();
    
    // Check if head is outside the map boundaries
    if (!map.IsInside(head)) {
        return true;
    }
    
    // Check if head collides with any body segment
    const auto& body_positions = snake.GetBodyPositions();
    // Start from index 1 to skip the head itself
    for (size_t i = 1; i < body_positions.size(); ++i) {
        if (body_positions[i].x == head.x && body_positions[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 *
 * @param snake The snake whose head position is checked
 * @param food The food whose position is checked
 * @return True if snake head overlaps with food position, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    Position head = snake.GetHeadPosition();
    Position food_pos = food.GetPosition();
    
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 *
 * This method should be called after each game cycle to update
 * game state such as snake growth when food is consumed.
 *
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param map The game map used for checks
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // Check if snake ate the food
    if (CheckFoodConsumption(snake, food)) {
        // Make snake grow
        snake.Grow();
        
        // Generate new food
        food.Consume(map, snake);
    }
}