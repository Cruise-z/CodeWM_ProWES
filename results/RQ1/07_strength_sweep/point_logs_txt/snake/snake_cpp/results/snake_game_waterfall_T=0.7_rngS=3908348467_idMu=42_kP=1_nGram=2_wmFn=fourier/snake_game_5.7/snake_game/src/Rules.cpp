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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from index 1 to avoid comparing head with itself
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (PositionsEqual(head, snake.GetBodySegment(i))) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return PositionsEqual(head, food_pos);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method could be extended to handle more complex game state updates
  // For now, it's a placeholder for potential future enhancements
  // that might involve scoring, level progression, etc.
  
  // Example of potential future use:
  // if (CheckFoodConsumption(*snake, *food)) {
  //   // Update score
  //   // Increase difficulty
  //   // etc.
  // }
}

bool Rules::PositionsEqual(const Position& pos1, const Position& pos2) const {
  return (pos1.x == pos2.x && pos1.y == pos2.y);
}