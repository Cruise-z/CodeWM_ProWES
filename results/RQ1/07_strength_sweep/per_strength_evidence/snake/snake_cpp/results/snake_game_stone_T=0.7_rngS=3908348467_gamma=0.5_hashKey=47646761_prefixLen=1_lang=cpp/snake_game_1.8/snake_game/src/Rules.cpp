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

bool Rules::CheckCollision(const Snake& snake) const {
  if (snake.GetLength() == 0) {
    return false;
  }

  // Get the head position
  Position head = snake.GetHeadPosition();
  
  // Check if head collides with boundaries
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We iterate through the body segments starting from index 1
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    Position segment = snake.GetBodySegment(i);
    if (segment.x == head.x && segment.y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsPresent()) {
    return false;
  }
  
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food) const {
  // This method could be extended to handle more complex game state updates
  // For now, it's a placeholder that ensures the snake and food are properly updated
  // The actual game loop in Game.cpp handles the logic of growing the snake and generating new food
}