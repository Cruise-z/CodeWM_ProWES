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

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head collides with boundaries
  Position head = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake head collides with its own body
  for (size_t i = 1; i < snake.body_.size(); ++i) {
    if (snake.body_[i].x == head.x && snake.body_[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map);
  }
}