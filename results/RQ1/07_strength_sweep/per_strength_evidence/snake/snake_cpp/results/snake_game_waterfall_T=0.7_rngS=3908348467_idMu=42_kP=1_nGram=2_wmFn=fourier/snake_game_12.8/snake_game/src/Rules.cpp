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
 * @brief Check if the snake has collided with itself or the map boundaries.
 *
 * @param snake The snake object to check for collisions
 * @param map The map object representing game boundaries
 * @return true if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    auto snake_pos = snake.GetPosition();
    if (snake_pos.empty()) {
        return true; // No snake, no collision (but probably game over state)
    }
    
    auto head = snake_pos.front();
    int head_x = head.first;
    int head_y = head.second;
    
    // Check if snake head is out of bounds
    if (head_x < 0 || head_x >= map.GetWidth() || 
        head_y < 0 || head_y >= map.GetHeight()) {
        return true;
    }
    
    // Check if snake head collides with its own body
    // Start from index 1 to avoid comparing head with itself
    for (size_t i = 1; i < snake_pos.size(); ++i) {
        if (snake_pos[i].first == head_x && snake_pos[i].second == head_y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed the food.
 *
 * @param snake The snake object to check against food
 * @param food The food object to check against snake
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    auto snake_pos = snake.GetPosition();
    if (snake_pos.empty()) {
        return false;
    }
    
    auto head = snake_pos.front();
    auto food_pos = food.GetPosition();
    
    return (head.first == food_pos.first && head.second == food_pos.second);
}

/**
 * @brief Update the game state based on current conditions.
 *
 * @param snake The snake object whose state might change
 * @param food The food object whose state might change
 * @param map The map object whose state might change
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // This method currently does nothing beyond what's already handled in Game::Run()
    // In a more complex implementation, it could:
    // - Handle score tracking
    // - Manage difficulty progression
    // - Implement power-ups
    // - Handle special game events
}