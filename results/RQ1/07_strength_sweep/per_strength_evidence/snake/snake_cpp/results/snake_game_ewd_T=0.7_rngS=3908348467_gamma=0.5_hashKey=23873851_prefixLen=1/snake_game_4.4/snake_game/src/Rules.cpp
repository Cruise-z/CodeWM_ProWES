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

Rules::Rules() : is_game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check collision with boundaries
  const auto head_position = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }

  // Check collision with self
  if (snake.HasCollidedWithSelf()) {
    return true;
  }

  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAvailable()) {
    return false;
  }

  const auto head_position = snake.GetHeadPosition();
  const auto food_position = food.GetPosition();

  return head_position == food_position;
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check if game is already over
  if (is_game_over_) {
    return false;
  }

  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_game_over_ = true;
    return false;
  }

  // Check if food is consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate();
  }

  return true;
}

}  // namespace snake_game