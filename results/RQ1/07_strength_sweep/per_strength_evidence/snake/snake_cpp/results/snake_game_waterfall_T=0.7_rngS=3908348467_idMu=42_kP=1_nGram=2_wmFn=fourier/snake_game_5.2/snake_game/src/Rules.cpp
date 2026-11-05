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
  auto head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsInBounds(head.first, head.second)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from the second segment since head position is checked above
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (PositionsEqual(head, snake.GetHeadPosition())) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto head = snake.GetHeadPosition();
  
  // Get the food position
  auto food_pos = food.GetPosition();
  
  // Check if they are at the same position
  return PositionsEqual(head, food_pos);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    // Game over logic would go here
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate(map.GetWidth() - 1, map.GetHeight() - 1);
  }
}

bool Rules::PositionsEqual(std::pair<int, int> pos1, std::pair<int, int> pos2) const {
  return (pos1.first == pos2.first && pos1.second == pos2.second);
}