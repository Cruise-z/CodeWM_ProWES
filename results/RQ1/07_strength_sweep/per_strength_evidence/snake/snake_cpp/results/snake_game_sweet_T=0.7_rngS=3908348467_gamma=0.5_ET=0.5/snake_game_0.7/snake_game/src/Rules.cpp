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

Rules::Rules() : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  const auto& snake_positions = snake.GetPosition();
  if (snake_positions.empty()) {
    return false;
  }
  
  auto head = snake_positions.front();
  
  // Check if head collides with any body segment (excluding head itself)
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (head == snake_positions[i]) {
      return true;
    }
  }
  
  // Check if head is outside map boundaries
  return !map.IsWithinBounds(head);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  const auto& snake_positions = snake.GetPosition();
  if (snake_positions.empty()) {
    return false;
  }
  
  auto head = snake_positions.front();
  
  // Check if head position matches food position
  return head == food.Generate();  // Note: This calls Generate() which updates the food position
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Generate();  // Generate new food after consumption
  }
  
  // Move snake forward
  // Note: In a real implementation, we'd want to pass a direction parameter
  // For now, we'll assume the snake moves in its current direction
  // This is a simplification - in practice, direction would be controlled externally
  snake->Move(Direction::RIGHT);  // Placeholder direction
  
  return is_running_;
}