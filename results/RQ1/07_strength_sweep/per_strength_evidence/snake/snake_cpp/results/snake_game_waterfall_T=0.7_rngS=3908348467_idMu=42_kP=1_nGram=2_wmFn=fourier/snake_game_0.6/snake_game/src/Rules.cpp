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

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  Position head_pos = snake.GetHeadPosition();
  
  // Check if snake head is out of bounds
  if (!map.IsWithinBounds(head_pos)) {
    return true;
  }
  
  // In a more complex implementation, we would check for self-collision
  // For now, we assume self-collision is handled elsewhere or not implemented
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // This method could handle more complex game state updates
  // For now, it's a placeholder for potential future extensions
  (void)snake;  // Suppress unused parameter warning
  (void)food;   // Suppress unused parameter warning
  (void)map;    // Suppress unused parameter warning
}