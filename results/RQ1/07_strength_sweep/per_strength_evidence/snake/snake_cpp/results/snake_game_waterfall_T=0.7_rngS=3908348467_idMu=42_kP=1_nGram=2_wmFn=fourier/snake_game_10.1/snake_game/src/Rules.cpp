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
#include <set>

/**
 * @brief Check if the snake has collided with itself or the map boundaries.
 *
 * @param snake The snake object to check for collisions
 * @param map The map object to check against
 * @return true if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    auto snake_positions = snake.GetPosition();
    if (snake_positions.empty()) {
        return true; // No snake, no collision (but shouldn't happen in normal gameplay)
    }
    
    auto head = snake_positions.front();
    int head_x = head.first;
    int head_y = head.second;
    
    // Check boundary collision
    if (head_x < 0 || head_x >= map.GetWidth() || 
        head_y < 0 || head_y >= map.GetHeight()) {
        return true;
    }
    
    // Check self collision (skip the head)
    for (size_t i = 1; i < snake_positions.size(); ++i) {
        if (snake_positions[i].first == head_x && snake_positions[i].second == head_y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed the food.
 *
 * @param snake The snake object to check
 * @param food The food object to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    auto snake_positions = snake.GetPosition();
    if (snake_positions.empty()) {
        return false;
    }
    
    auto head = snake_positions.front();
    auto food_pos = food.GetPosition();
    
    return (head.first == food_pos.first && head.second == food_pos.second);
}

/**
 * @brief Update the game state based on current conditions.
 *
 * @param snake The snake object to potentially grow
 * @param food The food object to potentially regenerate
 * @param map The map object for reference
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // This method currently does nothing beyond what's already handled in Game::Run()
    // In a more complex implementation, it could handle scoring, level progression, etc.
    // For now, it serves as a placeholder for potential future extensions
}