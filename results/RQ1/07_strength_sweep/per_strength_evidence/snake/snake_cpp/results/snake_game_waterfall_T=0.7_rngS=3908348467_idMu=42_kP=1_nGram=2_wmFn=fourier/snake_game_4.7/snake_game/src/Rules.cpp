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
  
  // Check if the head position is out of bounds
  if (!map.IsInBounds(head)) {
    return true;
  }
  
  // Check if the snake collides with itself
  // Iterate through all segments except the head
  for (size_t i = 1; i < snake.GetSize(); ++i) {
    if (PositionsEqual(head, snake.GetSegmentPosition(i))) {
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
  
  // Get the food position
  Position food_pos = food.GetPosition();
  
  // Check if the head position equals the food position
  return PositionsEqual(head, food_pos);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    // In a more complex implementation, this might trigger game over logic
    return;
  }
  
  // Check if food has been consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate(map);
  }
}

bool Rules::PositionsEqual(const Position& pos1, const Position& pos2) const {
  return (pos1.x == pos2.x && pos1.y == pos2.y);
}