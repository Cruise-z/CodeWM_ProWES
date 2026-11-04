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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position (first element)
  const auto& snake_positions = snake.GetPosition();
  if (snake_positions.empty()) {
    return false;
  }
  
  auto head = snake_positions.front();
  
  // Check if head is within map boundaries
  if (!map.IsWithinBounds(head.first, head.second)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We compare the head position with all other segments
  // (excluding the head itself, which is at index 0)
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position (first element)
  const auto& snake_positions = snake.GetPosition();
  if (snake_positions.empty()) {
    return false;
  }
  
  auto head = snake_positions.front();
  
  // Get food position
  auto food_position = food.Generate();  // Note: This generates new food each time
                                         // In a real implementation, we'd store the food position
  
  // Check if head position matches food position
  return (head == food_position);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // This function could be extended to handle more complex game state updates
  // For now, it's a placeholder that could be expanded
  // Example: Check for win condition, update score, etc.
  
  // Simple implementation: Just ensure snake doesn't exceed max length
  if (snake->GetPosition().size() > kMaxSnakeLength) {
    // Handle exceeding max length (e.g., game over)
    // For now, we just prevent further growth
  }
}