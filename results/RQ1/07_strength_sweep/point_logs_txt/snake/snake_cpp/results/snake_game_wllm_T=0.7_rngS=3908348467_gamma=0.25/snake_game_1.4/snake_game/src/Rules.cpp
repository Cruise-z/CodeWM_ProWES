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

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position (first element)
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  
  // Check if head is within map boundaries
  if (!map.IsWithinBounds(head.first, head.second)) {
    return true;
  }
  
  // Check for self-collision (head collides with any body segment)
  // We skip the first element (head) and compare with the rest
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  
  // Get food position
  auto food_pos = food.Consume();
  
  // Restore food position (we're just checking, not consuming)
  // In a real implementation, we'd have a way to peek at food position
  // For now, we assume food is present and check if snake head matches
  // This is a simplified version - in practice, we'd need better food tracking
  return false;  // Placeholder - actual implementation depends on Food interface changes
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // This method could be extended to handle more complex game state updates
  // For now, it's a placeholder that could be expanded in the future
  // It's called to allow rules to update any necessary internal state
  
  // Example of potential future expansion:
  // - Update score
  // - Check win condition
  // - Manage game speed
  // - Handle special items
  
  // Currently does nothing, but could be enhanced
}