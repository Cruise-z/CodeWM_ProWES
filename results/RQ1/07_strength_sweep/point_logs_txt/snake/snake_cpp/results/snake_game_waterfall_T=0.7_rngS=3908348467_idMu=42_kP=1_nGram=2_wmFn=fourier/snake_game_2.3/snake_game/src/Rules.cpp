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
 *
 * Initializes the rules engine with default settings.
 */
Rules::Rules() : is_running_(true) {}

/**
 * @brief Check if the snake has collided with itself or the boundaries.
 *
 * @param snake The snake to check for collisions.
 * @param map The game map to check boundaries against.
 * @return true if there is a collision, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  const auto& snake_positions = snake.GetPosition();
  auto head = snake_positions.front();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head.first, head.second)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from the second segment since head position is checked above
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i] == head) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Check if the snake has consumed the food.
 *
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Only check if food is active
  if (!food.IsActive()) {
    return false;
  }
  
  // Get the snake's head position
  const auto& snake_positions = snake.GetPosition();
  auto head = snake_positions.front();
  
  // Check if snake head position matches food position
  return head == food.GetPosition();
}

/**
 * @brief Update the game state based on current conditions.
 *
 * This method handles the logic for updating the game state,
 * such as growing the snake when food is consumed.
 *
 * @param snake The snake whose state may change.
 * @param food The food whose state may change.
 * @param map The game map.
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food at a random position
    // Note: We assume the map size is sufficient to place food
    food.Generate(map.GetWidth() - 1, map.GetHeight() - 1);
  }
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    // Game over logic could be implemented here
    is_running_ = false;
  }
}