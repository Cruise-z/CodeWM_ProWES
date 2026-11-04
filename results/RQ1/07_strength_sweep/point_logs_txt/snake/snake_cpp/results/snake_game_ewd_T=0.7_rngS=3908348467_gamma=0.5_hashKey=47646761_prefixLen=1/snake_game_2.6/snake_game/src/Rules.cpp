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
  // Get the snake's head position (first segment)
  auto head_position = snake.GetPosition()[0];
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_position.first, head_position.second)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from index 1 since index 0 is the head
  for (size_t i = 1; i < snake.GetPosition().size(); ++i) {
    if (snake.GetPosition()[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not active, it can't be consumed
  if (!food.GetPosition().first && !food.GetPosition().second) {
    return false;
  }
  
  // Check if snake head position matches food position
  auto head_position = snake.GetPosition()[0];
  auto food_position = food.GetPosition();
  
  return (head_position.first == food_position.first &&
          head_position.second == food_position.second);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // In a more complex implementation, this could update scores,
  // manage game speed, or handle other state changes
  
  // For now, just ensure the game continues running
  // This method could be expanded to handle more complex game logic
  (void)snake;   // Suppress unused parameter warning
  (void)food;   // Suppress unused parameter warning
  (void)map;    // Suppress unused parameter warning
}