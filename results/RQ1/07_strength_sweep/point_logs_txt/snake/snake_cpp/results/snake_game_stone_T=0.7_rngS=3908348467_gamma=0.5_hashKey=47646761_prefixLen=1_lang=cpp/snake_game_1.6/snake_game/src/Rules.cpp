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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  if (snake.GetLength() == 0) {
    return false;
  }
  
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head collides with map boundaries
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We iterate through all body segments except the first (which is the head)
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (head.x == snake.GetBodySegment(i).x && head.y == snake.GetBodySegment(i).y) {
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
  if (!snake || !food) {
    return;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food at a different location
    food->Generate(map_);
  }
}