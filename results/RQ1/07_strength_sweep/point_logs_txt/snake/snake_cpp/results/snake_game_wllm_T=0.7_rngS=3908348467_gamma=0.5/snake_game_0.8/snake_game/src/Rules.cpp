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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check collision with walls
  if (!IsValidPosition(snake.GetPosition().front().first, 
                       snake.GetPosition().front().second, 
                       map)) {
    return true;
  }
  
  // Check collision with self
  return CheckSelfCollision(snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  const auto& snake_position = snake.GetPosition();
  const auto food_position = food.Consume();
  
  // If no food was active, return false
  if (food_position.first == -1 && food_position.second == -1) {
    return false;
  }
  
  // Check if snake head is at food position
  return snake_position.front() == food_position;
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    // Game over logic would go here
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate();
  }
}

bool Rules::IsValidPosition(int x, int y, const Map& map) const {
  return x >= 0 && x < map.GetWidth() && y >= 0 && y < map.GetHeight();
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  const auto& positions = snake.GetPosition();
  const auto head = positions.front();
  
  // Start from index 1 to avoid comparing head with itself
  return std::any_of(positions.begin() + 1, positions.end(),
                     [&head](const std::pair<int, int>& pos) {
                       return pos == head;
                     });
}