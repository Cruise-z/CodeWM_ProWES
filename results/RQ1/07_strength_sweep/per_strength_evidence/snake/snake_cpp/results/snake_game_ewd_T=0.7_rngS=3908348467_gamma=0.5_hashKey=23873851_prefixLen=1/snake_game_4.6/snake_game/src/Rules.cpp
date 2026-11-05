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

namespace snake_game {

Rules::Rules()
    : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  auto head_position = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head_position.first, head_position.second)) {
    return true;
  }

  // Check if snake collides with itself
  return snake.HasCollidedWithSelf();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }

  auto snake_head = snake.GetHeadPosition();
  auto food_position = food.GetPosition();
  
  return (snake_head.first == food_position.first && 
          snake_head.second == food_position.second);
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions first
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }

  // Check if food was consumed
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Consume();
  }

  return is_running_;
}

}  // namespace snake_game