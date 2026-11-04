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

// Define static constant
const int Rules::kMaxSnakeLength = 100;

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const std::vector<Position> body = snake.GetBody();
  // Skip the first element (head) when checking for collisions
  auto body_it = body.begin() + 1;
  return std::any_of(
      body_it,
      body.end(),
      [&head](const Position& pos) {
        return pos.x == head.x && pos.y == head.y;
      });
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if snake head occupies the same position as food
  return snake_head.x == food_pos.x && snake_head.y == food_pos.y;
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // In a real implementation, this might handle scoring, level progression,
  // or other game state changes.
  // For now, we'll leave it empty as the core logic is handled elsewhere.
}