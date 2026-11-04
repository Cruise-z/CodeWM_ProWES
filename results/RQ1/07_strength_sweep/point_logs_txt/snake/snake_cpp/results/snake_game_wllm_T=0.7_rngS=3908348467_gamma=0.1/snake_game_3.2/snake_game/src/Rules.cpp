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
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if the head position matches any body segment (excluding the head itself)
  const auto& body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if the head position is outside the map boundaries
  return !map.IsWithinBounds(head);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is consumed, it cannot be eaten again
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get the snake's head position and food position
  Point head = snake.GetPosition();
  Point food_pos = food.GetPosition();
  
  // Check if they occupy the same position
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(const Snake& snake, const Food& food, const Map& map,
                            int32_t& score, bool& game_over) const {
  // Check for win condition (example: reaching a certain score)
  if (score >= kWinningScore) {
    game_over = true;
    return;
  }
  
  // Check for loss conditions (self-collision or boundary collision)
  if (CheckSelfCollision(snake) || CheckBoundaryCollision(snake, map)) {
    game_over = true;
    return;
  }
  
  // Handle food consumption (already handled in Game::run())
  // This function could be extended to handle more complex state transitions
}