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

Rules::Rules() : game_over_(false) {
  // Initialize rules engine with default state
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is outside map boundaries
  Point head = snake.GetHead();
  if (!map.IsWithinBoundaries(head)) {
    return true;
  }

  // Check if snake head collides with any body segment (excluding head itself)
  std::vector<Point> body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Point snake_head = snake.GetHead();
  Point food_position = food.GetPosition();
  
  return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collision
  if (CheckCollision(snake, map)) {
    game_over_ = true;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume food and grow snake
    food.Consume();
    snake.Grow();
    
    // Generate new food
    food.Generate(snake, map.GetWidth(), map.GetHeight());
  }
  
  return !game_over_;
}