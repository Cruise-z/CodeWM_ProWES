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

Rules::Rules() : score_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check collision with boundaries
  Position head = snake.GetHeadPosition();
  if (head.x < 0 || head.x >= map.GetWidth() || 
      head.y < 0 || head.y >= map.GetHeight()) {
    return true;
  }
  
  // Check collision with self
  return snake.HasCollidedWithSelf();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    score_++;  // Increment score when food is consumed
    food.Generate(map);  // Generate new food
  }
}

int Rules::GetScore() const {
  return score_;
}