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

Rules::Rules()
    : game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  if (snake.GetBody().empty()) {
    return false;
  }

  // Get the snake's head position
  Map::Position head = snake.GetHeadPosition();

  // Check if head collides with map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }

  // Check if head collides with snake's own body
  const auto& body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
    if (body[i] == head) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }

  return snake.GetHeadPosition() == food.GetPosition();
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Currently, this method doesn't modify any internal state
  // but could be extended to handle more complex game state updates
  // such as scoring, level progression, etc.
  
  // For now, just check if the game should end due to collision
  if (CheckCollision(*snake, map)) {
    game_over_ = true;
  }
}