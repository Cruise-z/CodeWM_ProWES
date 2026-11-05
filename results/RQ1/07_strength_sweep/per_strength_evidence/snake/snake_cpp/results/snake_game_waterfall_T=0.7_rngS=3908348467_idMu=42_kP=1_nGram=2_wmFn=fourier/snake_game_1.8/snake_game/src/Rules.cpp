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

Rules::Rules() : is_game_over_(false) {
  // Initialize rules engine
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.GetHeadPosition();
  
  // Check if head position is within map boundaries
  if (!map.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Iterate through all body segments except the head
  auto body = snake.GetBody();  // This method needs to be added to Snake class
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto head_position = snake.GetHeadPosition();
  
  // Get the food position
  auto food_position = food.GetPosition();
  
  // Check if snake head position matches food position
  return (head_position == food_position);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int& score) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_game_over_ = true;
    return false;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Increment score
    score++;
    
    // Generate new food
    food.Generate(map.GetWidth() - 1, map.GetHeight() - 1);
  }
  
  return !is_game_over_;
}