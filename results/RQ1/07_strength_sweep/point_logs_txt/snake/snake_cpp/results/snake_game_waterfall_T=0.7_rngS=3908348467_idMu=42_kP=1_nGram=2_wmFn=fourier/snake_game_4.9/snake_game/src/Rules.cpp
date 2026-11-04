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
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from the second segment since head position is checked above
  for (size_t i = 1; i < snake.GetSize(); ++i) {
    if (PositionsEqual(head, snake.GetSegment(i))) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not alive, it cannot be consumed
  if (!food.IsAlive()) {
    return false;
  }
  
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head position matches food position
  return PositionsEqual(head, food.GetPosition());
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method currently does nothing in the base implementation
  // In a more complex game, this might handle scoring, level progression, etc.
}

bool Rules::PositionsEqual(const Position& pos1, const Position& pos2) const {
  return (pos1.x == pos2.x && pos1.y == pos2.y);
}