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

Rules::Rules(const Map& map)
    : map_(map) {
  // Constructor initializes with reference to the game map
}

bool Rules::CheckCollision(const Snake& snake) const {
  if (snake.GetBody().empty()) {
    return false;  // Empty snake cannot collide
  }

  // Get the snake's head position
  Point head = snake.GetPosition();

  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head)) {
    return true;
  }

  // Check if head collides with any body segment (excluding head itself)
  const auto& body = snake.GetBody();
  // Skip the first element (head) when checking for collisions
  auto body_segments = body.begin() + 1;
  auto end = body.end();
  
  for (; body_segments != end; ++body_segments) {
    if (*body_segments == head) {
      return true;  // Collision with body segment
    }
  }

  return false;  // No collision detected
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake's head is at the same position as food
  return snake.GetPosition() == food.GetPosition();
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate(map_);
  }
}