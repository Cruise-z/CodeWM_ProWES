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

Rules::Rules() = default;

bool Rules::CheckSelfCollision(const Snake& snake) const {
  // Check if head collides with any body segment (excluding head itself)
  Position head = snake.GetHeadPosition();
  // Skip the first element (head) when comparing
  auto body_segments = snake.GetBody().begin() + 1;
  return std::find(body_segments, snake.GetBody().end(), head) != snake.GetBody().end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return snake.GetHeadPosition() == food.GetPosition();
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if snake has exceeded maximum length
  if (snake.GetBody().size() > kMaxSnakeLength) {
    return false;
  }
  
  // Check if snake has collided with itself
  if (CheckSelfCollision(snake)) {
    return false;
  }
  
  // Check if snake has consumed food
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
    food.Generate(map);
  }
  
  return true;
}