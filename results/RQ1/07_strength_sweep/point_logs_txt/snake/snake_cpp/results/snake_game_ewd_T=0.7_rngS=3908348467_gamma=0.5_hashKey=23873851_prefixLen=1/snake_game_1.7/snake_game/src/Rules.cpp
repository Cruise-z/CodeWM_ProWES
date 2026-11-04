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

bool Rules::CheckBoundaryCollision(const Snake& snake) const {
  Position head = snake.GetHeadPosition();
  return !map_.IsWithinBounds(head);
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  return snake.CheckSelfCollision();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAvailable()) {
    return false;
  }
  
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return snake_head == food_pos;
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over, 
                           std::uint32_t& score) const {
  // Check for boundary collision
  if (CheckBoundaryCollision(snake)) {
    game_over = true;
    return;
  }
  
  // Check for self collision
  if (CheckSelfCollision(snake)) {
    game_over = true;
    return;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Increment score
    score += 10;
    
    // Consume the food
    food.Consume();
  }
}