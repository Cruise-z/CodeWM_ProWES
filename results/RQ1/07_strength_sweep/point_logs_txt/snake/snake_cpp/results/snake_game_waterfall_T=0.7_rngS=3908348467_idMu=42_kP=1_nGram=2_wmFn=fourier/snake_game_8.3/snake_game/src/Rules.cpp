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
 * @brief Construct a new Rules object.
 */
Rules::Rules() : game_over_(false) {}

/**
 * @brief Check if the snake has collided with itself or the boundaries.
 *
 * @param snake The snake object to check for collisions
 * @param map The map object to check against boundaries
 * @return True if collision detected, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    auto head = snake.GetPosition().front();
    
    // Check boundary collision
    if (head.first < 0 || head.first >= map.GetWidth() || 
        head.second < 0 || head.second >= map.GetHeight()) {
        return true;
    }
    
    // Check self collision (skip the head)
    auto segments = snake.GetPosition();
    segments.erase(segments.begin());  // Remove head
    
    // Check if head position matches any segment
    return std::find(segments.begin(), segments.end(), head) != segments.end();
}

/**
 * @brief Check if the snake has consumed the food.
 *
 * @param snake The snake object to check
 * @param food The food object to check against
 * @return True if food consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    auto snake_head = snake.GetPosition().front();
    auto food_pos = food.GetPosition();
    
    return snake_head == food_pos;
}

/**
 * @brief Update the game state based on current conditions.
 *
 * @param snake The snake object to update
 * @param food The food object to update
 * @param map The map object to consider
 * @param score Reference to score variable to update
 * @return True if game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int& score) {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow snake
        snake.Grow();
        // Mark food as consumed
        food.Consume();
        // Increase score
        score += 10;
    }
    
    return true;
}

/**
 * @brief Check if the game is over.
 *
 * @return True if game is over, false otherwise
 */
bool Rules::IsGameOver() const {
    return game_over_;
}