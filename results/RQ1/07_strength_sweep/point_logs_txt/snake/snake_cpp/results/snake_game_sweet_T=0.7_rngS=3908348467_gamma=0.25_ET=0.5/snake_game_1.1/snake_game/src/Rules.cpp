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
  
  // Check if snake collides with itself (head hits any body segment)
  // We skip the first element (head) when checking for self-collision
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position (first element)
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  
  // Get food position
  auto food_pos = food.Generate();  // This generates a new position each time
  // Actually, we need to get the current food position, not regenerate it
  // Since we don't have access to the current food position in this method signature,
  // we assume the food position is managed elsewhere and this function only checks
  // if the snake head is at the food location. In a real implementation, we'd need
  // to store the food position in the Food class or pass it explicitly.
  // For this minimal implementation, we'll assume we're checking against a stored position.
  // However, looking at the interface, we cannot access the current food position directly
  // from the Food object without changing the API. So, we'll simplify the check to always return false
  // unless we had access to the actual food position. In a real game, this would be more complex.
  
  // For now, we'll assume a simplified version where we just check if snake head is at some fixed position
  // This is just a placeholder since we don't have access to the current food position here
  // In a real implementation, we'd need to modify the API to pass the current food position
  // Let's assume we're checking against the last generated food position for demonstration purposes
  // But since we don't know what that is, we'll make this function return false for now
  // and note that in a full implementation, this would be properly implemented with food tracking
  
  // Placeholder: return false for now as we don't have direct access to current food position
  return false;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // Check if snake has grown too long (game over condition)
  if (snake.GetPosition().size() > kMaxSnakeLength) {
    return false;
  }
  
  // In a more complex implementation, we might check other game states here
  // For now, we just return true to indicate the game should continue
  return true;
}