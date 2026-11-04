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
  
  // Check if the head position is within map bounds
  if (!map.IsWithinBounds(head)) {
    return true; // Collision with boundary
  }
  
  // Check if the snake collides with itself
  // Iterate through all segments except the head
  for (size_t i = 1; i < snake.GetSize(); ++i) {
    if (PositionsEqual(head, snake.GetSegment(i))) {
      return true; // Collision with self
    }
  }
  
  return false; // No collision
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Get the food position
  Position food_pos = food.GetPosition();
  
  // Check if they are at the same position
  return PositionsEqual(head, food_pos);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method currently does nothing in the base implementation
  // It's designed to be extendable for more complex game state updates
  (void)snake;   // Suppress unused parameter warning
  (void)food;   // Suppress unused parameter warning
  (void)map;    // Suppress unused parameter warning
}

bool Rules::PositionsEqual(const Position& pos1, const Position& pos2) const {
  return (pos1.x == pos2.x && pos1.y == pos2.y);
}