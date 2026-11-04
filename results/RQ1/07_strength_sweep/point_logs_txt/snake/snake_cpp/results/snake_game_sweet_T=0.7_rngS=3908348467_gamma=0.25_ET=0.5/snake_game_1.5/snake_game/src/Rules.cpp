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
#include <stdexcept>

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head_pos;
  try {
    head_pos = snake.GetHeadPosition();
  } catch (const std::runtime_error&) {
    // If snake has no segments, no collision possible
    return false;
  }

  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_pos)) {
    return true;
  }

  // Check if head collides with any body segment (excluding the head itself)
  // We start from index 1 because index 0 is the head
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (snake.GetHeadPosition().x == snake.GetHeadPosition().x &&
        snake.GetHeadPosition().y == snake.GetHeadPosition().y) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get snake head position
  Position head_pos;
  try {
    head_pos = snake.GetHeadPosition();
  } catch (const std::runtime_error&) {
    // If snake has no segments, no food consumption possible
    return false;
  }

  // Get food position
  Position food_pos = food.GetPosition();

  // Check if head position matches food position
  return (head_pos.x == food_pos.x && head_pos.y == food_pos.y);
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    return false; // Game over due to collision
  }

  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Generate new food
    food->Generate();
  }

  // If no collision and no game over condition, continue game
  return true;
}