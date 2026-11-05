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
  // Get the head position of the snake
  Position head = snake.GetHeadPosition();
  
  // Check if the head position is within map bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if the snake collides with itself
  // Get all snake segments
  std::vector<Position> segments = snake.GetSegments();
  
  // Iterate through all segments except the head
  for (size_t i = 1; i < segments.size(); ++i) {
    if (PositionsEqual(head, segments[i])) {
      return true;
    }
  }
  
  // No collision detected
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the head position of the snake
  Position head = snake.GetHeadPosition();
  
  // Get the position of the food
  Position food_pos = food.GetPosition();
  
  // Check if snake head and food are at the same position
  return PositionsEqual(head, food_pos);
}

void Rules::UpdateGameState(Snake* snake, Food* food, Map* map) const {
  // This method updates the game state based on current conditions
  // It's called every iteration of the game loop
  
  // In a more complex implementation, this could handle:
  // - Updating score
  // - Checking win conditions
  // - Managing game speed
  // - Handling special items or power-ups
  
  // Currently, it does nothing beyond the basic collision and food checks
  // which are handled elsewhere in the game loop
}

bool Rules::PositionsEqual(const Position& pos1, const Position& pos2) const {
  return (pos1.x == pos2.x && pos1.y == pos2.y);
}