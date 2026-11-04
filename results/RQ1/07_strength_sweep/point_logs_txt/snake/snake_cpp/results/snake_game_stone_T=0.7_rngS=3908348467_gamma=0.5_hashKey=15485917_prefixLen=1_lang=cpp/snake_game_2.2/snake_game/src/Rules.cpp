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

Rules::Rules()
    : score_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  if (!map.IsWithinBounds(snake.GetHead())) {
    return true;
  }

  // Check if snake head collides with its own body
  // We skip the first element (head) since it's always equal to itself
  auto head = snake.GetHead();
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (snake.body_[i] == head) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return snake.GetHead() == food.GetPosition();
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Increase score
    score_++;
    
    // Generate new food
    food.Generate(snake, Point(map.GetWidth(), map.GetHeight()));
  }
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_over = true;
    return false;
  }
  
  return true;
}