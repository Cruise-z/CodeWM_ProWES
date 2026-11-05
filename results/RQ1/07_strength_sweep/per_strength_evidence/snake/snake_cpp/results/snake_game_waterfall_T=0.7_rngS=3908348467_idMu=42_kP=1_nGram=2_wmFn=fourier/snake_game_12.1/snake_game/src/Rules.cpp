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
 * @param map The map object representing game boundaries
 * @return true if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get snake position
    const auto& snake_positions = snake.GetPosition();
    
    // Check if snake head is out of bounds
    auto head = snake_positions.front();
    if (head.first < 0 || head.first >= map.GetWidth() ||
        head.second < 0 || head.second >= map.GetHeight()) {
        return true;
    }
    
    // Check if snake head collides with its own body
    // Skip the first element (head) when checking for body collisions
    for (size_t i = 1; i < snake_positions.size(); ++i) {
        if (head.first == snake_positions[i].first &&
            head.second == snake_positions[i].second) {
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
    const auto& snake_positions = snake.GetPosition();
    auto food_position = food.GetPosition();
    
    // Check if snake head is at the same position as food
    if (!snake_positions.empty()) {
        auto head = snake_positions.front();
        if (head.first == food_position.first &&
            head.second == food_position.second) {
            return true;
        }
    }
    
    return false;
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
    // - Manage game speed progression
    // - Implement level advancement
    // - Handle special power-ups
    
    // Currently, all state updates happen in Game::Run()
}