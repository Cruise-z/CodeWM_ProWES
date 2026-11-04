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
  // Get the head position
  Point head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body
  return snake.CheckSelfCollision();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not available, it cannot be consumed
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get the head position of the snake
  Point head = snake.GetHeadPosition();
  
  // Get the position of the food
  Point food_pos = food.GetPosition();
  
  // Check if snake head occupies the same position as food
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // This method could be extended to handle more complex game state updates
  // For now, it just checks if the game should end due to collision
  if (CheckCollision(snake)) {
    game_over = true;
  }
}