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

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake collides with walls
  if (!IsPositionValid(snake.GetPosition().front().first, 
                       snake.GetPosition().front().second, 
                       map)) {
    return true;
  }
  
  // Check if snake collides with itself
  return CheckSelfCollision(snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto snake_head = snake.GetPosition().front();
  
  // Get the food position
  auto food_pos = food.Consume();
  
  // If food was consumed, check if the head position matches food position
  if (food_pos.first != -1 && food_pos.second != -1) {
    return (snake_head.first == food_pos.first && 
            snake_head.second == food_pos.second);
  }
  
  // If no food was active, return false
  return false;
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

bool Rules::IsPositionValid(int x, int y, const Map& map) const {
  return (x >= 0 && x < map.GetWidth() && y >= 0 && y < map.GetHeight());
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  const auto& positions = snake.GetPosition();
  if (positions.empty()) {
    return false;
  }
  
  // Get the head position
  auto head = positions.front();
  
  // Check if head collides with any other segment
  return std::any_of(positions.begin() + 1, positions.end(),
                     [&head](const std::pair<int, int>& pos) {
                       return pos.first == head.first && pos.second == head.second;
                     });
}