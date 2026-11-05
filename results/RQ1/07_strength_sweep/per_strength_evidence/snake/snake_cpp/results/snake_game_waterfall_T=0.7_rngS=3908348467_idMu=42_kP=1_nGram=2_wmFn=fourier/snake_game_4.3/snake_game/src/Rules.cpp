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
  return HasHeadCollision(snake) || IsOutOfBounds(snake, map);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  return snake.GetHeadPosition() == food.GetPosition();
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method could be extended to handle more complex game state updates
  // For now, it's a placeholder that ensures the snake and food are in valid states
  // after each game cycle
}

bool Rules::HasHeadCollision(const Snake& snake) const {
  return snake.HasSelfCollision();
}

bool Rules::IsOutOfBounds(const Snake& snake, const Map& map) const {
  return !map.IsWithinBounds(snake.GetHeadPosition());
}