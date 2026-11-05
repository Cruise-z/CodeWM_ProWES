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
#include <stdexcept>

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head_pos = snake.GetHeadPosition();
  
  // Check boundary collision
  if (head_pos.x < 0 || head_pos.x >= map.GetWidth() ||
      head_pos.y < 0 || head_pos.y >= map.GetHeight()) {
    return true;
  }
  
  // Check self collision
  return snake.HasCollidedWithSelf();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if snake head position matches food position
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Move the snake
  // Note: In a real implementation, this would be called with user input
  // For now, we'll move in a fixed direction for simplicity
  snake.Move(Direction::RIGHT);
  
  // Check if food needs to be regenerated
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate(map);
  }
}