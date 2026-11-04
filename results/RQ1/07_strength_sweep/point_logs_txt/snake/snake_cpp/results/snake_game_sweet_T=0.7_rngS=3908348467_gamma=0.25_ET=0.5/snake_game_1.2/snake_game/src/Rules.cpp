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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get snake head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  
  // Check if head is outside map boundaries
  if (!IsWithinBounds(head.first, head.second, map)) {
    return true;
  }
  
  // Check if snake collides with itself (head hits any body segment)
  // Skip the head in the comparison since it's always at position 0
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  auto food_position = food.GetPosition();
  
  return head == food_position;
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate();
  }
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    // Collision handling would go here
    // For now, we just return as the game loop handles termination
    return;
  }
}

bool Rules::IsWithinBounds(int x, int y, const Map& map) const {
  return x >= 0 && x < map.GetWidth() && y >= 0 && y < map.GetHeight();
}