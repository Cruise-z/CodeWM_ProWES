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
 * @param map The game map to enforce boundaries on.
 */
Rules::Rules(const Map& map)
    : map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake) const {
  // Check if snake is empty
  if (snake.GetLength() == 0) {
    return false;
  }
  
  // Get the snake head position
  const auto head_position = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the head position since that's where the snake is
  const auto positions = snake.GetPositions();
  for (size_t i = 1; i < positions.size(); ++i) {
    if (positions[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return bool True if the snake head is at the same position as the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not alive, it cannot be consumed
  if (!food.IsAlive()) {
    return false;
  }
  
  // Get the snake head position
  const auto head_position = snake.GetHeadPosition();
  
  // Get the food position
  const auto food_position = food.GetPosition();
  
  // Check if they match
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for updating game state, such as
 * growing the snake when food is consumed.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param should_grow Flag indicating whether the snake should grow.
 */
void Rules::UpdateGameState(Snake* snake, Food* food, bool should_grow) const {
  if (should_grow) {
    snake->Grow();
  }
  
  // If food was consumed, mark it as dead
  if (food->IsAlive()) {
    food->Consume();
  }
}