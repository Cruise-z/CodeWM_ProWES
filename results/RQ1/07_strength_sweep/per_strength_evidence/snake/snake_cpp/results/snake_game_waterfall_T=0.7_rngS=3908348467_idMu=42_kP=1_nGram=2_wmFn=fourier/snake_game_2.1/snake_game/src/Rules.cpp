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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the head in the comparison since it's the position we're checking
  std::vector<Position> segments = snake.GetSegments();
  for (size_t i = 1; i < segments.size(); ++i) {  // Start from index 1 to skip head
    if (PositionsEqual(head, segments[i])) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Get the food position
  Position food_pos = food.GetPosition();
  
  // Check if snake head and food are at the same position
  return PositionsEqual(head, food_pos);
}

void Rules::UpdateGameState(Snake* snake, Food* food, Map* map) const {
  // This method is meant to update game state based on current conditions
  // Currently, it does nothing as the actual logic is handled in Game::Run()
  // But it could be extended to handle more complex state updates
  (void)snake;  // Suppress unused parameter warning
  (void)food;   // Suppress unused parameter warning
  (void)map;    // Suppress unused parameter warning
}

bool Rules::PositionsEqual(const Position& pos1, const Position& pos2) const {
  return (pos1.x == pos2.x && pos1.y == pos2.y);
}